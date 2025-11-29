package com.seven.movie.common.component.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.gen.mh.webapps.listener.WebAppInformation;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import org.seamless.xhtml.XHTMLElement;

/* loaded from: classes9.dex */
public class LogService extends Service {
    private static final int MEMORY_LOG_FILE_MAX_SIZE = 10485760;
    private static final int MEMORY_LOG_FILE_MONITOR_INTERVAL = 600000;
    private static final int SDCARD_LOG_FILE_SAVE_DAYS = 7;
    private static final String TAG = "LogService";
    private String CURR_INSTALL_LOG_NAME;
    private String LOG_PATH_MEMORY_DIR;
    private String LOG_PATH_SDCARD_DIR;
    private String LOG_SERVICE_LOG_PATH;
    private LogTaskReceiver logTaskReceiver;
    private Process process;
    private SDStateMonitorReceiver sdStateReceiver;
    private PowerManager.WakeLock wakeLock;
    private OutputStreamWriter writer;
    private static SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd");
    private static String MONITOR_LOG_SIZE_ACTION = "MONITOR_LOG_SIZE";
    private static String SWITCH_LOG_FILE_ACTION = "SWITCH_LOG_FILE_ACTION";
    private final int SDCARD_TYPE = 0;
    private final int MEMORY_TYPE = 1;
    private int CURR_LOG_TYPE = 0;
    private String logServiceLogName = "Log.log";
    private SimpleDateFormat myLogSdf = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HHmmss");
    private boolean logSizeMoniting = false;

    private void deleteSDcardExpiredLog() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        init();
        register();
        deploySwitchLogFileTask();
        new LogCollectorThread().start();
    }

    private void init() {
        String format = logfile.format(new Date());
        this.LOG_PATH_MEMORY_DIR = getFilesDir().getAbsolutePath() + File.separator + XHTMLElement.XPATH_PREFIX + File.separator + format;
        StringBuilder sb = new StringBuilder();
        sb.append(this.LOG_PATH_MEMORY_DIR);
        sb.append(File.separator);
        sb.append(this.logServiceLogName);
        this.LOG_SERVICE_LOG_PATH = sb.toString();
        this.LOG_PATH_SDCARD_DIR = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + XHTMLElement.XPATH_PREFIX + File.separator + format;
        createLogDir();
        this.wakeLock = ((PowerManager) getApplicationContext().getSystemService("power")).newWakeLock(1, TAG);
        this.CURR_LOG_TYPE = getCurrLogType();
        Log.i(TAG, "LogService onCreate");
    }

    private void register() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addDataScheme("file");
        this.sdStateReceiver = new SDStateMonitorReceiver();
        registerReceiver(this.sdStateReceiver, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction(MONITOR_LOG_SIZE_ACTION);
        intentFilter2.addAction(SWITCH_LOG_FILE_ACTION);
        this.logTaskReceiver = new LogTaskReceiver();
        registerReceiver(this.logTaskReceiver, intentFilter2);
    }

    public int getCurrLogType() {
        return !Environment.getExternalStorageState().equals("mounted") ? 1 : 0;
    }

    private void deploySwitchLogFileTask() {
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, new Intent(SWITCH_LOG_FILE_ACTION), 0);
        Calendar instance = Calendar.getInstance();
        instance.add(5, 1);
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).setRepeating(0, instance.getTimeInMillis(), DateUtils.ONE_DAY_MILLIONS, broadcast);
        recordLogServiceLog("deployNextTask succ,next task time is:" + this.myLogSdf.format(instance.getTime()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class LogCollectorThread extends Thread {
        public LogCollectorThread() {
            super("LogCollectorThread");
            Log.d(LogService.TAG, "LogCollectorThread is create");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                LogService.this.wakeLock.acquire();
                LogService.this.clearLogCache();
                LogService.this.killLogcatProc(LogService.this.getProcessInfoList(LogService.this.getAllProcess()));
                LogService.this.createLogCollector();
                Thread.sleep(1000L);
                LogService.this.handleLog();
                LogService.this.wakeLock.release();
            } catch (Exception e) {
                e.printStackTrace();
                LogService.this.recordLogServiceLog(Log.getStackTraceString(e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0062 -> B:13:0x0068). Please submit an issue!!! */
    public void clearLogCache() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        arrayList.add("-c");
        Process process = null;
        try {
            try {
                try {
                    process = Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[arrayList.size()]));
                    StreamConsumer streamConsumer = new StreamConsumer(process.getErrorStream());
                    StreamConsumer streamConsumer2 = new StreamConsumer(process.getInputStream());
                    streamConsumer.start();
                    streamConsumer2.start();
                    if (process.waitFor() != 0) {
                        Log.e(TAG, " clearLogCache proc.waitFor() != 0");
                        recordLogServiceLog("clearLogCache clearLogCache proc.waitFor() != 0");
                    }
                    process.destroy();
                } catch (Exception e) {
                    Log.e(TAG, "clearLogCache failed", e);
                    recordLogServiceLog("clearLogCache failed");
                    process.destroy();
                }
            } catch (Throwable th) {
                try {
                    process.destroy();
                } catch (Exception e2) {
                    Log.e(TAG, "clearLogCache failed", e2);
                    recordLogServiceLog("clearLogCache failed");
                }
                throw th;
            }
        } catch (Exception e3) {
            while (true) {
                Log.e(TAG, "clearLogCache failed", e3);
                recordLogServiceLog("clearLogCache failed");
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void killLogcatProc(List<ProcessInfo> list) {
        Process process = this.process;
        if (process != null) {
            process.destroy();
        }
        String appUser = getAppUser(getPackageName(), list);
        for (ProcessInfo processInfo : list) {
            if (processInfo.name.toLowerCase().equals("logcat") && processInfo.user.equals(appUser)) {
                Process.killProcess(Integer.parseInt(processInfo.pid));
            }
        }
    }

    private String getAppUser(String str, List<ProcessInfo> list) {
        for (ProcessInfo processInfo : list) {
            if (processInfo.name.equals(str)) {
                return processInfo.user;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ProcessInfo> getProcessInfoList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < list.size(); i++) {
            String[] split = list.get(i).split(ConstantUtils.PLACEHOLDER_STR_ONE);
            ArrayList arrayList2 = new ArrayList();
            for (String str : split) {
                if (!"".equals(str)) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.size() == 9) {
                ProcessInfo processInfo = new ProcessInfo();
                processInfo.user = (String) arrayList2.get(0);
                processInfo.pid = (String) arrayList2.get(1);
                processInfo.ppid = (String) arrayList2.get(2);
                processInfo.name = (String) arrayList2.get(8);
                arrayList.add(processInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getAllProcess() {
        ArrayList arrayList = new ArrayList();
        Process process = null;
        try {
            try {
                try {
                    process = Runtime.getRuntime().exec("ps");
                    StreamConsumer streamConsumer = new StreamConsumer(process.getErrorStream());
                    StreamConsumer streamConsumer2 = new StreamConsumer(process.getInputStream(), arrayList);
                    streamConsumer.start();
                    streamConsumer2.start();
                    if (process.waitFor() != 0) {
                        Log.e(TAG, "getAllProcess proc.waitFor() != 0");
                        recordLogServiceLog("getAllProcess proc.waitFor() != 0");
                    }
                    process.destroy();
                } catch (Exception e) {
                    Log.e(TAG, "getAllProcess failed", e);
                    recordLogServiceLog("getAllProcess failed");
                    process.destroy();
                }
            } catch (Exception e2) {
                Log.e(TAG, "getAllProcess failed", e2);
                recordLogServiceLog("getAllProcess failed");
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                process.destroy();
            } catch (Exception e3) {
                Log.e(TAG, "getAllProcess failed", e3);
                recordLogServiceLog("getAllProcess failed");
            }
            throw th;
        }
    }

    public void createLogCollector() {
        String str = this.sdf.format(new Date()) + ".log";
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        arrayList.add("-f");
        arrayList.add(getLogPath());
        arrayList.add("-v");
        arrayList.add(AopConstants.TIME_KEY);
        arrayList.add("*:D");
        try {
            this.process = Runtime.getRuntime().exec((String[]) arrayList.toArray(new String[arrayList.size()]));
            recordLogServiceLog("start collecting the log,and log name is:" + str);
        } catch (Exception e) {
            Log.e(TAG, "CollectorThread == >" + e.getMessage(), e);
            recordLogServiceLog("CollectorThread == >" + e.getMessage());
        }
    }

    public String getLogPath() {
        createLogDir();
        String str = "full_" + this.sdf.format(new Date()) + ".log";
        if (this.CURR_LOG_TYPE == 1) {
            this.CURR_INSTALL_LOG_NAME = str;
            Log.d(TAG, "Log stored in memory, the path is:" + this.LOG_PATH_MEMORY_DIR + File.separator + str);
            return this.LOG_PATH_MEMORY_DIR + File.separator + str;
        }
        this.CURR_INSTALL_LOG_NAME = null;
        Log.d(TAG, "Log stored in SDcard, the path is:" + this.LOG_PATH_SDCARD_DIR + File.separator + str);
        return this.LOG_PATH_SDCARD_DIR + File.separator + str;
    }

    public void handleLog() {
        if (this.CURR_LOG_TYPE == 1) {
            deployLogSizeMonitorTask();
            deleteMemoryExpiredLog();
            return;
        }
        moveLogfile();
        cancelLogSizeMonitorTask();
        deleteSDcardExpiredLog();
    }

    private void deployLogSizeMonitorTask() {
        if (!this.logSizeMoniting) {
            this.logSizeMoniting = true;
            ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).setRepeating(0, System.currentTimeMillis(), 600000L, PendingIntent.getBroadcast(this, 0, new Intent(MONITOR_LOG_SIZE_ACTION), 0));
            Log.d(TAG, "deployLogSizeMonitorTask() succ !");
        }
    }

    private void cancelLogSizeMonitorTask() {
        this.logSizeMoniting = false;
        ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(this, 0, new Intent(MONITOR_LOG_SIZE_ACTION), 0));
        Log.d(TAG, "canelLogSizeMonitorTask() succ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLogSize() {
        String str = this.CURR_INSTALL_LOG_NAME;
        if (str != null && !"".equals(str)) {
            File file = new File(this.LOG_PATH_MEMORY_DIR + File.separator + this.CURR_INSTALL_LOG_NAME);
            if (file.exists()) {
                Log.d(TAG, "checkLog() ==> The size of the log is too big?");
                if (file.length() >= WebAppInformation.maxCacheSize) {
                    Log.d(TAG, "The log's size is too big!");
                    new LogCollectorThread().start();
                }
            }
        }
    }

    private void createLogDir() {
        File file = new File(this.LOG_PATH_MEMORY_DIR);
        if (!file.isDirectory() && !file.mkdirs()) {
            file.mkdirs();
        }
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file2 = new File(this.LOG_PATH_SDCARD_DIR);
            if (!file2.isDirectory() && !file2.mkdirs()) {
                recordLogServiceLog("move file failed,dir is not created succ");
            }
        }
    }

    private void moveLogfile() {
        File[] listFiles;
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(this.LOG_PATH_SDCARD_DIR);
            if (file.isDirectory() || file.mkdirs()) {
                File file2 = new File(this.LOG_PATH_MEMORY_DIR);
                if (file2.isDirectory()) {
                    for (File file3 : file2.listFiles()) {
                        String name = file3.getName();
                        if (!this.logServiceLogName.equals(name)) {
                            if (copy(file3, new File(this.LOG_PATH_SDCARD_DIR + File.separator + name))) {
                                file3.delete();
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean canDeleteSDLog(String str) {
        Calendar instance = Calendar.getInstance();
        instance.add(5, -7);
        try {
            return this.sdf.parse(str).before(instance.getTime());
        } catch (ParseException e) {
            Log.e(TAG, e.getMessage(), e);
            return false;
        }
    }

    private void deleteMemoryExpiredLog() {
        File file = new File(this.LOG_PATH_MEMORY_DIR);
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            Arrays.sort(listFiles, new FileComparator());
            for (int i = 0; i < listFiles.length - 2; i++) {
                File file2 = listFiles[i];
                if (!this.logServiceLogName.equals(file2.getName()) && !file2.getName().equals(this.CURR_INSTALL_LOG_NAME)) {
                    file2.delete();
                    Log.d(TAG, "delete expired log success,the log path is:" + file2.getAbsolutePath());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0077 A[Catch: IOException -> 0x0034, TryCatch #3 {IOException -> 0x0034, blocks: (B:16:0x002d, B:35:0x006b, B:37:0x0070, B:41:0x0077, B:43:0x007c), top: B:47:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c A[Catch: IOException -> 0x0034, TRY_LEAVE, TryCatch #3 {IOException -> 0x0034, blocks: (B:16:0x002d, B:35:0x006b, B:37:0x0070, B:41:0x0077, B:43:0x007c), top: B:47:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean copy(java.io.File r8, java.io.File r9) {
        /*
            r7 = this;
            java.lang.String r0 = "copy file fail"
            java.lang.String r1 = "LogService"
            r2 = 0
            r3 = 0
            boolean r4 = r9.exists()     // Catch: all -> 0x0057, Exception -> 0x005a
            if (r4 != 0) goto L_0x0013
            boolean r4 = r9.createNewFile()     // Catch: all -> 0x0057, Exception -> 0x005a
            if (r4 != 0) goto L_0x0013
            return r3
        L_0x0013:
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0057, Exception -> 0x005a
            r4.<init>(r8)     // Catch: all -> 0x0057, Exception -> 0x005a
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch: all -> 0x004f, Exception -> 0x0053
            r8.<init>(r9)     // Catch: all -> 0x004f, Exception -> 0x0053
            r9 = 8192(0x2000, float:1.14794E-41)
            byte[] r9 = new byte[r9]     // Catch: all -> 0x0043, Exception -> 0x0049
        L_0x0021:
            int r2 = r4.read(r9)     // Catch: all -> 0x0043, Exception -> 0x0049
            r5 = -1
            if (r2 == r5) goto L_0x002c
            r8.write(r9, r3, r2)     // Catch: all -> 0x0043, Exception -> 0x0049
            goto L_0x0021
        L_0x002c:
            r9 = 1
            r4.close()     // Catch: IOException -> 0x0034
            r8.close()     // Catch: IOException -> 0x0034
            return r9
        L_0x0034:
            r8 = move-exception
            r8.printStackTrace()
            java.lang.String r9 = r8.getMessage()
            android.util.Log.e(r1, r9, r8)
            r7.recordLogServiceLog(r0)
            return r3
        L_0x0043:
            r9 = move-exception
            r2 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0075
        L_0x0049:
            r9 = move-exception
            r2 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x005c
        L_0x004f:
            r8 = move-exception
            r9 = r2
            r2 = r4
            goto L_0x0075
        L_0x0053:
            r8 = move-exception
            r9 = r2
            r2 = r4
            goto L_0x005c
        L_0x0057:
            r8 = move-exception
            r9 = r2
            goto L_0x0075
        L_0x005a:
            r8 = move-exception
            r9 = r2
        L_0x005c:
            r8.printStackTrace()     // Catch: all -> 0x0074
            java.lang.String r4 = r8.getMessage()     // Catch: all -> 0x0074
            android.util.Log.e(r1, r4, r8)     // Catch: all -> 0x0074
            r7.recordLogServiceLog(r0)     // Catch: all -> 0x0074
            if (r2 == 0) goto L_0x006e
            r2.close()     // Catch: IOException -> 0x0034
        L_0x006e:
            if (r9 == 0) goto L_0x0073
            r9.close()     // Catch: IOException -> 0x0034
        L_0x0073:
            return r3
        L_0x0074:
            r8 = move-exception
        L_0x0075:
            if (r2 == 0) goto L_0x007a
            r2.close()     // Catch: IOException -> 0x0034
        L_0x007a:
            if (r9 == 0) goto L_0x007f
            r9.close()     // Catch: IOException -> 0x0034
        L_0x007f:
            goto L_0x0081
        L_0x0080:
            throw r8
        L_0x0081:
            goto L_0x0080
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.common.component.service.LogService.copy(java.io.File, java.io.File):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordLogServiceLog(String str) {
        if (this.writer != null) {
            try {
                Date date = new Date();
                OutputStreamWriter outputStreamWriter = this.writer;
                outputStreamWriter.write(this.myLogSdf.format(date) + " : " + str);
                this.writer.write(IOUtils.LINE_SEPARATOR_UNIX);
                this.writer.flush();
            } catch (IOException e) {
                e.printStackTrace();
                Log.e(TAG, e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getFileNameWithoutExtension(String str) {
        return str.substring(0, str.indexOf("."));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class ProcessInfo {
        public String name;
        public String pid;
        public String ppid;
        public String user;

        ProcessInfo() {
        }

        public String toString() {
            return "user=" + this.user + " pid=" + this.pid + " ppid=" + this.ppid + " name=" + this.name;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class StreamConsumer extends Thread {
        InputStream is;
        List<String> list;

        StreamConsumer(InputStream inputStream) {
            this.is = inputStream;
        }

        StreamConsumer(InputStream inputStream, List<String> list) {
            this.is = inputStream;
            this.list = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.is));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null && readLine.contains(LogService.this.getPackageName())) {
                        if (this.list != null) {
                            this.list.add(readLine);
                        }
                    } else {
                        return;
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class SDStateMonitorReceiver extends BroadcastReceiver {
        SDStateMonitorReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                if (LogService.this.CURR_LOG_TYPE == 0) {
                    Log.d(LogService.TAG, "SDcar is UNMOUNTED");
                    LogService.this.CURR_LOG_TYPE = 1;
                    new LogCollectorThread().start();
                }
            } else if (LogService.this.CURR_LOG_TYPE == 1) {
                Log.d(LogService.TAG, "SDcar is MOUNTED");
                LogService.this.CURR_LOG_TYPE = 0;
                new LogCollectorThread().start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class LogTaskReceiver extends BroadcastReceiver {
        LogTaskReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (LogService.SWITCH_LOG_FILE_ACTION.equals(action)) {
                new LogCollectorThread().start();
            } else if (LogService.MONITOR_LOG_SIZE_ACTION.equals(action)) {
                LogService.this.checkLogSize();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes9.dex */
    public class FileComparator implements Comparator<File> {
        FileComparator() {
        }

        public int compare(File file, File file2) {
            if (LogService.this.logServiceLogName.equals(file.getName())) {
                return -1;
            }
            if (LogService.this.logServiceLogName.equals(file2.getName())) {
                return 1;
            }
            try {
                return LogService.this.sdf.parse(LogService.this.getFileNameWithoutExtension(file.getName())).before(LogService.this.sdf.parse(LogService.this.getFileNameWithoutExtension(file2.getName()))) ? -1 : 1;
            } catch (ParseException unused) {
                return 0;
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        recordLogServiceLog("LogService onDestroy");
        OutputStreamWriter outputStreamWriter = this.writer;
        if (outputStreamWriter != null) {
            try {
                outputStreamWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Process process = this.process;
        if (process != null) {
            process.destroy();
        }
        unregisterReceiver(this.sdStateReceiver);
        unregisterReceiver(this.logTaskReceiver);
    }
}
