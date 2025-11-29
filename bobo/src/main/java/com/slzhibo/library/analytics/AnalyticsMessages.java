package com.slzhibo.library.analytics;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.util.NetworkUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
public class AnalyticsMessages {
    private static final int DELETE_ALL = 4;
    private static final int FLUSH_QUEUE = 3;
    private static final Map<Context, AnalyticsMessages> S_INSTANCES = new HashMap();
    private static final String TAG = "SA.AnalyticsMessages";
    private GetAnalyticsDataListener listener;
    private final Context mContext;
    private final DbAdapter mDbAdapter = DbAdapter.getInstance();
    private final Worker mWorker = new Worker();

    public void setAnalyticsDataListener(GetAnalyticsDataListener getAnalyticsDataListener) {
        this.listener = getAnalyticsDataListener;
    }

    private AnalyticsMessages(Context context) {
        this.mContext = context;
    }

    public static AnalyticsMessages getInstance(Context context) {
        AnalyticsMessages analyticsMessages;
        synchronized (S_INSTANCES) {
            Context applicationContext = context.getApplicationContext();
            if (!S_INSTANCES.containsKey(applicationContext)) {
                analyticsMessages = new AnalyticsMessages(applicationContext);
                S_INSTANCES.put(applicationContext, analyticsMessages);
            } else {
                analyticsMessages = S_INSTANCES.get(applicationContext);
            }
        }
        return analyticsMessages;
    }

    private static byte[] slurp(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr, 0, bArr.length);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void enqueueEventMessage(JSONObject jSONObject) {
        try {
            synchronized (this.mDbAdapter) {
                this.mDbAdapter.addJSON(jSONObject);
                Message obtain = Message.obtain();
                obtain.what = 3;
                this.mWorker.runMessageOnce(obtain, (long) SensorsDataAPI.sharedInstance(this.mContext).getFlushInterval());
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: package-private */
    public void flush() {
        Message obtain = Message.obtain();
        obtain.what = 3;
        this.mWorker.runMessage(obtain);
    }

    /* access modifiers changed from: package-private */
    public void flush(long j) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        this.mWorker.runMessageOnce(obtain, j);
    }

    /* access modifiers changed from: package-private */
    public void deleteAll() {
        Message obtain = Message.obtain();
        obtain.what = 4;
        this.mWorker.runMessage(obtain);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendData() {
        List<JSONObject> generateDataEntity;
        GetAnalyticsDataListener getAnalyticsDataListener;
        try {
            if (!SensorsDataAPI.sharedInstance(this.mContext).isNetworkRequestEnable() || !SensorsDataAPI.mIsMainProcess || !NetworkUtils.isNetworkAvailable(this.mContext) || !NetworkUtils.isShouldFlush(NetworkUtils.networkType(this.mContext), SensorsDataAPI.sharedInstance(this.mContext).getFlushNetworkPolicy())) {
                return;
            }
        } catch (Exception unused) {
        }
        synchronized (this.mDbAdapter) {
            generateDataEntity = this.mDbAdapter.generateDataEntity();
        }
        if ((generateDataEntity != null || generateDataEntity.size() != 0) && (getAnalyticsDataListener = this.listener) != null) {
            getAnalyticsDataListener.getAnalyticsDataList(generateDataEntity);
        }
    }

    /* access modifiers changed from: private */
    public class Worker {
        private Handler mHandler;
        private final Object mHandlerLock = new Object();

        Worker() {
            HandlerThread handlerThread = new HandlerThread("com.slzhibo.live.analytics.AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.mHandler = new AnalyticsMessageHandler(handlerThread.getLooper());
        }

        /* access modifiers changed from: package-private */
        public void runMessage(Message message) {
            synchronized (this.mHandlerLock) {
                if (this.mHandler != null) {
                    this.mHandler.sendMessage(message);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void runMessageOnce(Message message, long j) {
            synchronized (this.mHandlerLock) {
                if (this.mHandler != null) {
                    if (!this.mHandler.hasMessages(message.what)) {
                        this.mHandler.sendMessageDelayed(message, j);
                    }
                }
            }
        }

        private class AnalyticsMessageHandler extends Handler {
            AnalyticsMessageHandler(Looper looper) {
                super(looper);
            }

            public void handleMessage(Message message) {
                if (message.what == 3) {
                    AnalyticsMessages.this.sendData();
                } else if (message.what == 4) {
                    try {
                        AnalyticsMessages.this.mDbAdapter.deleteAllEvents();
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
    }
}
