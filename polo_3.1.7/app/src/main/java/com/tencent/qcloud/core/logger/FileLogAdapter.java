package com.tencent.qcloud.core.logger;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class FileLogAdapter implements LogAdapter {
    public static final long BUFFER_SIZE = 32768;
    public static final String LOG_DIR = "QCloudLogs";
    public static final long LOG_FLUSH_DURATION = 10000;
    public static final int MAX_FILE_COUNT = 30;
    public static final int MAX_FILE_SIZE = 3145728;
    public static final int MSG_FLUSH_ALL = 0;
    public static final int MSG_FLUSH_CONTENT = 1;
    public static FileLogAdapter instance;
    public static final byte[] object = new byte[0];
    public String alias;
    public Handler handler;
    public File latestLogFile;
    public File logRootDir;
    public int minPriority;
    public List<e.u.c.a.b.a> bufferRecord = Collections.synchronizedList(new ArrayList());
    public volatile long mBufferSize = 0;

    /* loaded from: classes2.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 0) {
                FileLogAdapter.this.flush();
                sendEmptyMessageDelayed(0, 10000L);
            } else if (i2 == 1) {
                FileLogAdapter.this.input();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Comparator<File> {
        public b(FileLogAdapter fileLogAdapter) {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Comparator<File> {
        public c(FileLogAdapter fileLogAdapter) {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
        }
    }

    public FileLogAdapter(Context context, String str, int i2) {
        this.alias = str;
        this.minPriority = i2;
        this.logRootDir = new File(context.getExternalCacheDir() + File.separator + LOG_DIR);
        HandlerThread handlerThread = new HandlerThread("log_handlerThread", 1);
        handlerThread.start();
        this.handler = new a(handlerThread.getLooper());
        Message obtainMessage = this.handler.obtainMessage();
        obtainMessage.what = 0;
        this.handler.sendMessage(obtainMessage);
    }

    private void cleanFilesIfNecessary(File[] fileArr) {
        if (fileArr != null && fileArr.length >= 30) {
            fileArr[fileArr.length - 1].delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void flush() {
        if (this.mBufferSize > 0) {
            write(this.bufferRecord);
            this.bufferRecord.clear();
            this.mBufferSize = 0L;
        }
    }

    private String formatDateString(long j) {
        return new SimpleDateFormat("yyyy-MM-dd.HH-mm-ss", Locale.getDefault()).format(Long.valueOf(j));
    }

    public static FileLogAdapter getInstance(Context context, String str) {
        return getInstance(context, str, 4);
    }

    private File getLogFile(long j) {
        File[] listFiles = this.logRootDir.listFiles();
        if (this.latestLogFile == null) {
            if (!this.logRootDir.exists() && !this.logRootDir.mkdirs()) {
                return null;
            }
            if (listFiles != null && listFiles.length > 0) {
                Arrays.sort(listFiles, new c(this));
                this.latestLogFile = listFiles[0];
            }
        }
        File file = this.latestLogFile;
        if (file != null && file.length() < 3145728 && isSameDay(this.latestLogFile.getName().replace(".log", ""), j)) {
            return this.latestLogFile;
        }
        this.latestLogFile = new File(this.logRootDir + File.separator + formatDateString(j) + ".log");
        cleanFilesIfNecessary(listFiles);
        return this.latestLogFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void input() {
        if (this.mBufferSize > 32768) {
            flush();
        }
    }

    private boolean isSameDay(String str, long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd.HH-mm-ss", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            return simpleDateFormat2.format(simpleDateFormat.parse(str)).equals(simpleDateFormat2.format(Long.valueOf(j)));
        } catch (ParseException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private void write(List<e.u.c.a.b.a> list) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileNotFoundException e2;
        IOException e3;
        synchronized (object) {
            if (list != null) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        File logFile = getLogFile(System.currentTimeMillis());
                        if (logFile != null) {
                            fileOutputStream = new FileOutputStream(logFile, true);
                            for (int i2 = 0; i2 < list.size(); i2++) {
                                try {
                                    fileOutputStream.write(list.get(i2).toString().getBytes("UTF-8"));
                                } catch (FileNotFoundException e4) {
                                    e2 = e4;
                                    fileOutputStream2 = fileOutputStream;
                                    e2.printStackTrace();
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e5) {
                                            e = e5;
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (IOException e6) {
                                    e3 = e6;
                                    fileOutputStream2 = fileOutputStream;
                                    e3.printStackTrace();
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e7) {
                                            e = e7;
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException e8) {
                                            e8.printStackTrace();
                                        }
                                    }
                                    throw th;
                                }
                            }
                            fileOutputStream.flush();
                            fileOutputStream2 = fileOutputStream;
                        }
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e9) {
                                e = e9;
                                e.printStackTrace();
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (FileNotFoundException e10) {
                    e2 = e10;
                } catch (IOException e11) {
                    e3 = e11;
                }
            }
        }
    }

    public File[] getLogFilesDesc(int i2) {
        if (this.logRootDir.listFiles() == null || this.logRootDir.listFiles().length <= 0) {
            return null;
        }
        File[] listFiles = this.logRootDir.listFiles();
        Arrays.sort(listFiles, new b(this));
        File[] fileArr = new File[Math.min(i2, listFiles.length)];
        System.arraycopy(listFiles, 0, fileArr, 0, fileArr.length);
        return fileArr;
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public boolean isLoggable(int i2, String str) {
        return i2 >= this.minPriority;
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public synchronized void log(int i2, String str, String str2, Throwable th) {
        e.u.c.a.b.a aVar = new e.u.c.a.b.a(str, i2, str2, th);
        this.bufferRecord.add(aVar);
        this.mBufferSize += aVar.a();
        this.handler.removeMessages(1);
        this.handler.sendEmptyMessageDelayed(1, 500L);
    }

    public static FileLogAdapter getInstance(Context context, String str, int i2) {
        synchronized (FileLogAdapter.class) {
            if (instance == null) {
                instance = new FileLogAdapter(context, str, i2);
            }
        }
        return instance;
    }
}
