package org.eclipse.jetty.util;

import com.slzhibo.library.utils.DateUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

public class RolloverFileOutputStream extends FilterOutputStream {
    static final String ROLLOVER_FILE_BACKUP_FORMAT = "HHmmssSSS";
    static final String ROLLOVER_FILE_DATE_FORMAT = "yyyy_MM_dd";
    static final int ROLLOVER_FILE_RETAIN_DAYS = 31;
    static final String YYYY_MM_DD = "yyyy_mm_dd";
    private static Timer __rollover;
    private boolean _append;
    private File _file;
    private SimpleDateFormat _fileBackupFormat;
    private SimpleDateFormat _fileDateFormat;
    private String _filename;
    private int _retainDays;
    private RollTask _rollTask;

    private class RollTask extends TimerTask {
        private RollTask() {
        }

        public void run() {
            try {
                RolloverFileOutputStream.this.setFile();
                RolloverFileOutputStream.this.removeOldFiles();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public RolloverFileOutputStream(String str) throws IOException {
        this(str, true, 31);
    }

    public RolloverFileOutputStream(String str, boolean z) throws IOException {
        this(str, z, 31);
    }

    public RolloverFileOutputStream(String str, boolean z, int i) throws IOException {
        this(str, z, i, TimeZone.getDefault());
    }

    public RolloverFileOutputStream(String str, boolean z, int i, TimeZone timeZone) throws IOException {
        this(str, z, i, timeZone, null, null);
    }

    public RolloverFileOutputStream(String str, boolean z, int i, TimeZone timeZone, String str2, String str3) throws IOException {
        super(null);
        if (str2 == null) {
            str2 = ROLLOVER_FILE_DATE_FORMAT;
        }
        this._fileDateFormat = new SimpleDateFormat(str2);
        if (str3 == null) {
            str3 = ROLLOVER_FILE_BACKUP_FORMAT;
        }
        this._fileBackupFormat = new SimpleDateFormat(str3);
        this._fileBackupFormat.setTimeZone(timeZone);
        this._fileDateFormat.setTimeZone(timeZone);
        if (str != null) {
            str = str.trim();
            if (str.length() == null) {
                str = null;
            }
        }
        if (str != null) {
            this._filename = str;
            this._append = z;
            this._retainDays = i;
            setFile();
            synchronized (RolloverFileOutputStream.class) {
                if (!__rollover) {
                    __rollover = new Timer(RolloverFileOutputStream.class.getName(), true);
                }
                this._rollTask = new RollTask();
                z = Calendar.getInstance();
                z.setTimeZone(timeZone);
                String gregorianCalendar = new GregorianCalendar(z.get(1), z.get(2), z.get(5), 23, 0);
                gregorianCalendar.setTimeZone(timeZone);
                gregorianCalendar.add(true, 1);
                __rollover.scheduleAtFixedRate(this._rollTask, gregorianCalendar.getTime(), 86400000);
            }
            return;
        }
        throw new IllegalArgumentException("Invalid filename");
    }

    public String getFilename() {
        return this._filename;
    }

    public String getDatedFilename() {
        File file = this._file;
        if (file == null) {
            return null;
        }
        return file.toString();
    }

    public int getRetainDays() {
        return this._retainDays;
    }

    private synchronized void setFile() throws IOException {
        this._filename = new File(this._filename).getCanonicalPath();
        File file = new File(this._filename);
        File file2 = new File(file.getParent());
        StringBuilder stringBuilder;
        if (file2.isDirectory() && file2.canWrite()) {
            Date date = new Date();
            String name = file.getName();
            int indexOf = name.toLowerCase(Locale.ENGLISH).indexOf(YYYY_MM_DD);
            if (indexOf >= 0) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(name.substring(0, indexOf));
                stringBuilder2.append(this._fileDateFormat.format(date));
                stringBuilder2.append(name.substring(indexOf + 10));
                file = new File(file2, stringBuilder2.toString());
            }
            if (file.exists()) {
                if (!file.canWrite()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Cannot write log file ");
                    stringBuilder.append(file);
                    throw new IOException(stringBuilder.toString());
                }
            }
            if (this.out == null || !file.equals(this._file)) {
                this._file = file;
                if (!this._append && file.exists()) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(file.toString());
                    stringBuilder3.append(".");
                    stringBuilder3.append(this._fileBackupFormat.format(date));
                    file.renameTo(new File(stringBuilder3.toString()));
                }
                OutputStream outputStream = this.out;
                this.out = new FileOutputStream(file.toString(), this._append);
                if (outputStream != null) {
                    outputStream.close();
                }
            }
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot write log directory ");
            stringBuilder.append(file2);
            throw new IOException(stringBuilder.toString());
        }
    }

    private void removeOldFiles() {
        if (this._retainDays > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            File file = new File(this._filename);
            File file2 = new File(file.getParent());
            String name = file.getName();
            int indexOf = name.toLowerCase(Locale.ENGLISH).indexOf(YYYY_MM_DD);
            if (indexOf >= 0) {
                int i = 0;
                String substring = name.substring(0, indexOf);
                name = name.substring(indexOf + 10);
                String[] list = file2.list();
                while (i < list.length) {
                    String str = list[i];
                    if (str.startsWith(substring) && str.indexOf(name, substring.length()) >= 0) {
                        File file3 = new File(file2, str);
                        if ((currentTimeMillis - file3.lastModified()) / DateUtils.ONE_DAY_MILLIONS > ((long) this._retainDays)) {
                            file3.delete();
                        }
                    }
                    i++;
                }
            }
        }
    }

    public void write(byte[] bArr) throws IOException {
        this.out.write(bArr);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }

    public void close() throws IOException {
        synchronized (RolloverFileOutputStream.class) {
            try {
                super.close();
                this.out = null;
                this._file = null;
                this._rollTask.cancel();
            } catch (Throwable th) {
                this.out = null;
                this._file = null;
            }
        }
    }
}
