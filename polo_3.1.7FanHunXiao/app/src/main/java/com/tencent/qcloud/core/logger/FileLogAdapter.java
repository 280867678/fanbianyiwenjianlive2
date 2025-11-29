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
import p067e.p452u.p462c.p463a.p465b.FileLogItem;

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
    public List<FileLogItem> bufferRecord = Collections.synchronizedList(new ArrayList());
    public volatile long mBufferSize = 0;

    /* renamed from: com.tencent.qcloud.core.logger.FileLogAdapter$a */
    /* loaded from: classes2.dex */
    public class HandlerC3457a extends Handler {
        public HandlerC3457a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                FileLogAdapter.this.flush();
                sendEmptyMessageDelayed(0, 10000L);
            } else if (i == 1) {
                FileLogAdapter.this.input();
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.logger.FileLogAdapter$b */
    /* loaded from: classes2.dex */
    public class C3458b implements Comparator<File> {
        public C3458b(FileLogAdapter fileLogAdapter) {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
        }
    }

    /* renamed from: com.tencent.qcloud.core.logger.FileLogAdapter$c */
    /* loaded from: classes2.dex */
    public class C3459c implements Comparator<File> {
        public C3459c(FileLogAdapter fileLogAdapter) {
        }

        /* renamed from: a */
        public int compare(File file, File file2) {
            return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
        }
    }

    public FileLogAdapter(Context context, String str, int i) {
        this.alias = str;
        this.minPriority = i;
        this.logRootDir = new File(context.getExternalCacheDir() + File.separator + LOG_DIR);
        HandlerThread handlerThread = new HandlerThread("log_handlerThread", 1);
        handlerThread.start();
        this.handler = new HandlerC3457a(handlerThread.getLooper());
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
                Arrays.sort(listFiles, new C3459c(this));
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
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void write(List<FileLogItem> list) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileNotFoundException e;
        IOException e2;
        synchronized (object) {
            if (list != null) {
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        File logFile = getLogFile(System.currentTimeMillis());
                        if (logFile != null) {
                            fileOutputStream = new FileOutputStream(logFile, true);
                            for (int i = 0; i < list.size(); i++) {
                                try {
                                    fileOutputStream.write(list.get(i).toString().getBytes("UTF-8"));
                                } catch (FileNotFoundException e3) {
                                    e = e3;
                                    fileOutputStream2 = fileOutputStream;
                                    e.printStackTrace();
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e4) {
                                            e = e4;
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (IOException e5) {
                                    e2 = e5;
                                    fileOutputStream2 = fileOutputStream;
                                    e2.printStackTrace();
                                    if (fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.close();
                                        } catch (IOException e6) {
                                            e = e6;
                                            e.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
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
                            } catch (IOException e8) {
                                e = e8;
                                e.printStackTrace();
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (FileNotFoundException e9) {
                    e = e9;
                } catch (IOException e10) {
                    e2 = e10;
                }
            }
        }
    }

    public File[] getLogFilesDesc(int i) {
        if (this.logRootDir.listFiles() == null || this.logRootDir.listFiles().length <= 0) {
            return null;
        }
        File[] listFiles = this.logRootDir.listFiles();
        Arrays.sort(listFiles, new C3458b(this));
        File[] fileArr = new File[Math.min(i, listFiles.length)];
        System.arraycopy(listFiles, 0, fileArr, 0, fileArr.length);
        return fileArr;
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public boolean isLoggable(int i, String str) {
        return i >= this.minPriority;
    }

    @Override // com.tencent.qcloud.core.logger.LogAdapter
    public synchronized void log(int i, String str, String str2, Throwable th) {
        FileLogItem aVar = new FileLogItem(str, i, str2, th);
        this.bufferRecord.add(aVar);
        this.mBufferSize += aVar.m943a();
        this.handler.removeMessages(1);
        this.handler.sendEmptyMessageDelayed(1, 500L);
    }

    public static FileLogAdapter getInstance(Context context, String str, int i) {
        synchronized (FileLogAdapter.class) {
            if (instance == null) {
                instance = new FileLogAdapter(context, str, i);
            }
        }
        return instance;
    }
}
