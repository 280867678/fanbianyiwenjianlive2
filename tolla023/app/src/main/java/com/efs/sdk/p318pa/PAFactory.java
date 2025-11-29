package com.efs.sdk.p318pa;

import android.content.Context;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.p318pa.config.ConfigManager;
import com.efs.sdk.p318pa.config.IEfsReporter;
import com.efs.sdk.p318pa.config.PackageLevel;
import com.efs.sdk.p318pa.p319a.C4265c;
import java.util.HashMap;

/* renamed from: com.efs.sdk.pa.PAFactory */
/* loaded from: classes.dex */
public class PAFactory {
    private static final long DEFAULT_TIME_OUT_TIME = 2000;
    private static final long INVALID_TIME_OUT_TIME = 0;
    private static final long MAX_TIME_OUT_TIME = 4000;
    private static final String TAG = "pafactory";
    static final ThreadLocal<AbstractC4256PA> sThreadLocal = new ThreadLocal<>();
    private ConfigManager mConfigManager;
    private Context mContext;
    private HashMap<String, String> mExtend;
    private EfsReporter mReporter;
    private IEfsReporter mReporterFactory;
    private String mSerial;
    private String mSver;
    private long mTimeOutTime;
    private PATraceListener mTraceListener;

    /* renamed from: com.efs.sdk.pa.PAFactory$Builder */
    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        private PackageLevel f15642a;

        /* renamed from: b */
        private IEfsReporter f15643b;

        /* renamed from: c */
        private boolean f15644c;

        /* renamed from: d */
        private Context f15645d;

        /* renamed from: e */
        private String f15646e;

        /* renamed from: f */
        private HashMap<String, String> f15647f;

        /* renamed from: g */
        private String f15648g;

        /* renamed from: h */
        private long f15649h = PAFactory.DEFAULT_TIME_OUT_TIME;

        /* renamed from: i */
        private PATraceListener f15650i;

        public Builder(Context context, IEfsReporter iEfsReporter) {
            if (context != null) {
                if (iEfsReporter == null) {
                    throw new RuntimeException("reporter Should Not Empty");
                }
                this.f15643b = iEfsReporter;
                this.f15645d = context;
                return;
            }
            throw new RuntimeException("context Should Not null");
        }

        public PAFactory build() {
            if (this.f15642a != null) {
                return new PAFactory(this.f15645d, this.f15642a, this.f15643b, this.f15644c, this.f15646e, this.f15647f, this.f15648g, this.f15649h, this.f15650i);
            }
            throw new RuntimeException(String.format("%s Should Not Null", ""));
        }

        public Builder extendLogInfo(HashMap<String, String> hashMap) {
            this.f15647f = hashMap;
            return this;
        }

        public Builder isNewInstall(boolean z) {
            this.f15644c = z;
            return this;
        }

        public Builder packageLevel(PackageLevel packageLevel) {
            this.f15642a = packageLevel;
            return this;
        }

        public Builder serial(String str) {
            this.f15646e = str;
            return this;
        }

        public Builder sver(String str) {
            this.f15648g = str;
            return this;
        }

        public Builder timeoutTime(long j) {
            if (j <= PAFactory.INVALID_TIME_OUT_TIME) {
                Log.w(PAFactory.TAG, "Timeout time is invalid, and the default value 2s will be used");
                this.f15649h = PAFactory.DEFAULT_TIME_OUT_TIME;
            } else if (j > PAFactory.MAX_TIME_OUT_TIME) {
                Log.w(PAFactory.TAG, "Timeout time over 4s is not recommended, and the default value 2s will be used");
                this.f15649h = PAFactory.DEFAULT_TIME_OUT_TIME;
                return this;
            } else {
                this.f15649h = j;
            }
            return this;
        }

        public Builder traceListener(PATraceListener pATraceListener) {
            this.f15650i = pATraceListener;
            return this;
        }
    }

    private PAFactory(Context context, PackageLevel packageLevel, IEfsReporter iEfsReporter, boolean z, String str, HashMap<String, String> hashMap, String str2, long j, PATraceListener pATraceListener) {
        this.mReporterFactory = iEfsReporter;
        this.mSerial = str;
        this.mExtend = hashMap;
        this.mSver = str2;
        this.mContext = context;
        this.mTraceListener = pATraceListener;
        this.mTimeOutTime = j;
        this.mConfigManager = new ConfigManager(context, packageLevel, iEfsReporter, z);
    }

    public ConfigManager getConfigManager() {
        return this.mConfigManager;
    }

    public HashMap<String, String> getExtend() {
        return this.mExtend;
    }

    public synchronized AbstractC4256PA getPaInstance() {
        AbstractC4256PA abstractC4256PA;
        ThreadLocal<AbstractC4256PA> threadLocal = sThreadLocal;
        abstractC4256PA = threadLocal.get();
        if (abstractC4256PA == null) {
            abstractC4256PA = new C4265c(this.mConfigManager.enableTracer());
            abstractC4256PA.registerPAANRListener(this.mContext, new C4258a(this), this.mTimeOutTime);
            threadLocal.set(abstractC4256PA);
        }
        return abstractC4256PA;
    }

    public EfsReporter getReporter() {
        if (this.mReporter == null) {
            IEfsReporter iEfsReporter = this.mReporterFactory;
            this.mReporter = iEfsReporter != null ? iEfsReporter.getReporter() : null;
        }
        return this.mReporter;
    }

    public String getSerial() {
        return this.mSerial;
    }

    public String getSver() {
        return this.mSver;
    }

    public PATraceListener getTraceListener() {
        return this.mTraceListener;
    }
}
