package com.tencent.qcloud.core.logger;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class RecordLog {
    private static final long BUFFER_SIZE = 32768;
    public static final String LOG_DIR = "QCloudLogs";
    private static final long LOG_FLUSH_DURATION = 10000;
    private static final int MAX_FILE_COUNT = 30;
    private static final int MAX_FILE_SIZE = 32768;
    private static final int MSG_DELETE_FILE = 2;
    private static final int MSG_FLUSH_ALL = 0;
    private static final int MSG_FLUSH_CONTENT = 1;
    private String flag;
    private Handler handler;
    private String logRootDir;
    private static final byte[] object = new byte[0];
    private static final byte[] instance = new byte[0];
    private static RecordLog recordLog = null;
    private FileFilter fileFilter = new FileFilter() { // from class: com.tencent.qcloud.core.logger.RecordLog.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            StringBuilder sb = new StringBuilder();
            sb.append(".");
            sb.append(RecordLog.this.flag);
            sb.append(".log");
            return name.endsWith(sb.toString()) && RecordLog.this.getIndexFromFile(file) != -1;
        }
    };
    private List<Record> bufferRecord = Collections.synchronizedList(new ArrayList());
    private volatile long mBufferSize = 0;

    private RecordLog(Context context, String str) {
        this.flag = null;
        this.logRootDir = null;
        this.handler = null;
        this.flag = str;
        this.logRootDir = context.getExternalCacheDir() + File.separator + LOG_DIR;
        HandlerThread handlerThread = new HandlerThread("log_handlerThread", 1);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper()) { // from class: com.tencent.qcloud.core.logger.RecordLog.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                switch (message.what) {
                    case 0:
                        RecordLog.this.flush();
                        sendEmptyMessageDelayed(0, RecordLog.LOG_FLUSH_DURATION);
                        return;
                    case 1:
                        RecordLog.this.input();
                        return;
                    default:
                        return;
                }
            }
        };
        Message obtainMessage = this.handler.obtainMessage();
        obtainMessage.what = 0;
        this.handler.sendMessage(obtainMessage);
    }

    public static RecordLog getInstance(Context context, String str) {
        RecordLog recordLog2;
        synchronized (instance) {
            if (recordLog == null) {
                recordLog = new RecordLog(context, str);
            }
            recordLog2 = recordLog;
        }
        return recordLog2;
    }

    String getTodayDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }

    String getLongDate(long j) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(j));
    }

    File getLogFileDir() {
        File file = new File(this.logRootDir + File.separator + getTodayDate());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    File getLogFile(long j) {
        String str = this.logRootDir + File.separator + getLongDate(j);
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
            return new File(str, "1." + this.flag + ".log");
        }
        File[] listFiles = file.listFiles(this.fileFilter);
        if (listFiles == null || listFiles.length == 0) {
            return new File(str, "1." + this.flag + ".log");
        }
        Arrays.sort(listFiles, new Comparator<File>() { // from class: com.tencent.qcloud.core.logger.RecordLog.3
            public int compare(File file2, File file3) {
                return RecordLog.this.getIndexFromFile(file2) - RecordLog.this.getIndexFromFile(file3);
            }
        });
        File file2 = listFiles[listFiles.length - 1];
        if (file2.length() > BUFFER_SIZE) {
            file2 = new File(str, "" + (getIndexFromFile(file2) + 1) + "." + this.flag + ".log");
        }
        int length = listFiles.length + 1;
        for (int i = 0; i < length - 30; i++) {
            listFiles[i].delete();
        }
        return file2;
    }

    int getIndexFromFile(File file) {
        try {
            String name = file.getName();
            return Integer.valueOf(name.substring(0, name.indexOf(46))).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    void write(List<Record> list) {
        Throwable th;
        FileNotFoundException e;
        IOException e2;
        synchronized (object) {
            if (list != null) {
                int i = null;
                FileOutputStream fileOutputStream = null;
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        i = new FileOutputStream(getLogFile(System.currentTimeMillis()), true);
                        int i2 = 0;
                        while (i2 < list.size()) {
                            try {
                                i.write(list.get(i2).toString().getBytes("UTF-8"));
                                i2++;
                            } catch (FileNotFoundException e3) {
                                e = e3;
                                fileOutputStream2 = i;
                                e.printStackTrace();
                                i = fileOutputStream2;
                                if (fileOutputStream2 != null) {
                                    try {
                                        fileOutputStream2.close();
                                        i = fileOutputStream2;
                                    } catch (IOException e4) {
                                        e = e4;
                                        e.printStackTrace();
                                    }
                                }
                            } catch (IOException e5) {
                                e2 = e5;
                                fileOutputStream = i;
                                e2.printStackTrace();
                                i = fileOutputStream;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        i = fileOutputStream;
                                    } catch (IOException e6) {
                                        e = e6;
                                        e.printStackTrace();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (i != null) {
                                    try {
                                        i.close();
                                    } catch (IOException e7) {
                                        e7.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        i.flush();
                        try {
                            i.close();
                            i = i2;
                        } catch (IOException e8) {
                            e = e8;
                            e.printStackTrace();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (FileNotFoundException e9) {
                    e = e9;
                } catch (IOException e10) {
                    e2 = e10;
                }
            }
        }
    }

    public synchronized void appendRecord(String str, RecordLevel recordLevel, String str2, Throwable th) {
        Record record = new Record(str, recordLevel, str2, th);
        this.bufferRecord.add(record);
        this.mBufferSize += record.getLength();
        this.handler.removeMessages(1);
        this.handler.sendEmptyMessageDelayed(1, 500L);
    }

    synchronized void flush() {
        if (this.mBufferSize > 0) {
            write(this.bufferRecord);
            this.bufferRecord.clear();
            this.mBufferSize = 0L;
        }
    }

    synchronized void input() {
        if (this.mBufferSize > BUFFER_SIZE) {
            flush();
        }
    }
}
