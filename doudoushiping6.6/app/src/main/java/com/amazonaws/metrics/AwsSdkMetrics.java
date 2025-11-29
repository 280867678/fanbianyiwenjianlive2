package com.amazonaws.metrics;

import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.PropertiesCredentials;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.MetricCollector;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSServiceMetrics;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public enum AwsSdkMetrics {
    ;
    
    public static final String AWS_CREDENTAIL_PROPERTIES_FILE = "credentialFile";
    public static final String CLOUDWATCH_REGION = "cloudwatchRegion";
    public static final String DEFAULT_METRIC_NAMESPACE = "AWSSDK/Java";
    public static final String EXCLUDE_MACHINE_METRICS = "excludeMachineMetrics";
    public static final String HOST_METRIC_NAME = "hostMetricName";
    public static final String INCLUDE_PER_HOST_METRICS = "includePerHostMetrics";
    public static final String JVM_METRIC_NAME = "jvmMetricName";
    public static final String METRIC_NAME_SPACE = "metricNameSpace";
    public static final String METRIC_QUEUE_SIZE = "metricQueueSize";
    public static final String QUEUE_POLL_TIMEOUT_MILLI = "getQueuePollTimeoutMilli";
    public static final String USE_SINGLE_METRIC_NAMESPACE = "useSingleMetricNamespace";

    /* renamed from: a */
    private static final int f6427a = 1000;

    /* renamed from: b */
    private static final String f6428b = "com.amazonaws.management:type=" + AwsSdkMetrics.class.getSimpleName();

    /* renamed from: c */
    private static final String f6429c = "com.amazonaws.metrics.internal.cloudwatch.DefaultMetricCollectorFactory";

    /* renamed from: d */
    private static final boolean f6430d;

    /* renamed from: e */
    private static volatile AWSCredentialsProvider f6431e;

    /* renamed from: f */
    private static volatile boolean f6432f;

    /* renamed from: g */
    private static volatile boolean f6433g;

    /* renamed from: h */
    private static volatile Regions f6434h;

    /* renamed from: i */
    private static volatile Integer f6435i;

    /* renamed from: j */
    private static volatile Long f6436j;

    /* renamed from: k */
    private static volatile String f6437k;

    /* renamed from: l */
    private static volatile String f6438l;

    /* renamed from: m */
    private static volatile String f6439m;

    /* renamed from: n */
    private static volatile String f6440n;

    /* renamed from: o */
    private static volatile boolean f6441o;

    /* renamed from: p */
    private static final MetricRegistry f6442p;

    /* renamed from: q */
    private static volatile MetricCollector f6443q;

    /* renamed from: r */
    private static boolean f6444r;

    static {
        f6437k = DEFAULT_METRIC_NAMESPACE;
        String property = System.getProperty(SDKGlobalConfiguration.f5933b);
        f6430d = property != null;
        if (f6430d) {
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (String str : property.split(C16737c.f52602r)) {
                String trim = str.trim();
                if (!z && EXCLUDE_MACHINE_METRICS.equals(trim)) {
                    z = true;
                } else if (!z2 && INCLUDE_PER_HOST_METRICS.equals(trim)) {
                    z2 = true;
                } else if (z3 || !USE_SINGLE_METRIC_NAMESPACE.equals(trim)) {
                    String[] split = trim.split("=");
                    if (split.length == 2) {
                        String trim2 = split[0].trim();
                        String trim3 = split[1].trim();
                        try {
                            if (AWS_CREDENTAIL_PROPERTIES_FILE.equals(trim2)) {
                                m65833a(trim3);
                            } else if (CLOUDWATCH_REGION.equals(trim2)) {
                                f6434h = Regions.fromName(trim3);
                            } else if (METRIC_QUEUE_SIZE.equals(trim2)) {
                                Integer num = new Integer(trim3);
                                if (num.intValue() >= 1) {
                                    f6435i = num;
                                } else {
                                    throw new IllegalArgumentException("metricQueueSize must be at least 1");
                                }
                            } else if (QUEUE_POLL_TIMEOUT_MILLI.equals(trim2)) {
                                Long l = new Long(trim3);
                                if (l.intValue() >= 1000) {
                                    f6436j = l;
                                } else {
                                    throw new IllegalArgumentException("getQueuePollTimeoutMilli must be at least 1000");
                                }
                            } else if (METRIC_NAME_SPACE.equals(trim2)) {
                                f6437k = trim3;
                            } else if (JVM_METRIC_NAME.equals(trim2)) {
                                f6439m = trim3;
                            } else if (HOST_METRIC_NAME.equals(trim2)) {
                                f6440n = trim3;
                            } else {
                                LogFactory.m65837a(AwsSdkMetrics.class).mo65850b("Ignoring unrecognized parameter: " + trim);
                            }
                        } catch (Exception e) {
                            LogFactory.m65837a(AwsSdkMetrics.class).mo65849b("Ignoring failure", e);
                        }
                    } else {
                        continue;
                    }
                } else {
                    z3 = true;
                }
            }
            f6432f = z;
            f6433g = z2;
            f6441o = z3;
        }
        f6442p = new MetricRegistry();
    }

    public static <T extends RequestMetricCollector> T getRequestMetricCollector() {
        if (f6443q == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f6443q == null ? (T) RequestMetricCollector.f6457a : (T) f6443q.mo65815d();
    }

    public static <T extends ServiceMetricCollector> T getServiceMetricCollector() {
        if (f6443q == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f6443q == null ? (T) ServiceMetricCollector.f6461a : (T) f6443q.mo65814e();
    }

    static MetricCollector getInternalMetricCollector() {
        return f6443q;
    }

    public static <T extends MetricCollector> T getMetricCollector() {
        if (f6443q == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f6443q == null ? (T) MetricCollector.f6453a : (T) f6443q;
    }

    public static synchronized void setMetricCollector(MetricCollector metricCollector) {
        synchronized (AwsSdkMetrics.class) {
            MetricCollector metricCollector2 = f6443q;
            f6443q = metricCollector;
            if (metricCollector2 != null) {
                metricCollector2.mo65817b();
            }
        }
    }

    public static void setMachineMetricsExcluded(boolean z) {
        f6432f = z;
    }

    public static void setPerHostMetricsIncluded(boolean z) {
        f6433g = z;
    }

    public static boolean isDefaultMetricsEnabled() {
        return f6430d;
    }

    public static boolean isSingleMetricNamespace() {
        return f6441o;
    }

    public static void setSingleMetricNamespace(boolean z) {
        f6441o = z;
    }

    public static boolean isMetricsEnabled() {
        MetricCollector metricCollector = f6443q;
        return metricCollector != null && metricCollector.mo65816c();
    }

    public static boolean isMachineMetricExcluded() {
        return f6432f;
    }

    public static boolean isPerHostMetricIncluded() {
        return f6433g;
    }

    public static boolean isPerHostMetricEnabled() {
        if (f6433g) {
            return true;
        }
        String str = f6440n;
        return (str == null ? "" : str.trim()).length() > 0;
    }

    public static synchronized boolean enableDefaultMetrics() {
        synchronized (AwsSdkMetrics.class) {
            if (f6443q == null || !f6443q.mo65816c()) {
                if (!f6444r) {
                    f6444r = true;
                    try {
                        MetricCollector a = ((MetricCollector.Factory) Class.forName(f6429c).newInstance()).m65813a();
                        if (a != null) {
                            setMetricCollector(a);
                            f6444r = false;
                            return true;
                        }
                    } catch (Exception e) {
                        LogFactory.m65837a(AwsSdkMetrics.class).mo65843d("Failed to enable the default metrics", e);
                    }
                    f6444r = false;
                } else {
                    throw new IllegalStateException("Reentrancy is not allowed");
                }
            }
            return false;
        }
    }

    public static void disableMetrics() {
        setMetricCollector(MetricCollector.f6453a);
    }

    public static boolean add(MetricType metricType) {
        if (metricType == null) {
            return false;
        }
        return f6442p.m65831a(metricType);
    }

    public static <T extends MetricType> boolean addAll(Collection<T> collection) {
        if (collection == null || collection.size() == 0) {
            return false;
        }
        return f6442p.m65830a(collection);
    }

    public static <T extends MetricType> void set(Collection<T> collection) {
        f6442p.m65827b(collection);
    }

    public static boolean remove(MetricType metricType) {
        if (metricType == null) {
            return false;
        }
        return f6442p.m65828b(metricType);
    }

    public static Set<MetricType> getPredefinedMetrics() {
        return f6442p.m65832a();
    }

    public static AWSCredentialsProvider getCredentialProvider() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement.getClassName().equals(f6429c)) {
                return f6431e;
            }
        }
        SecurityException securityException = new SecurityException();
        LogFactory.m65837a(AwsSdkMetrics.class).mo65843d("Illegal attempt to access the credential provider", securityException);
        throw securityException;
    }

    public static synchronized void setCredentialProvider(AWSCredentialsProvider aWSCredentialsProvider) {
        synchronized (AwsSdkMetrics.class) {
            f6431e = aWSCredentialsProvider;
        }
    }

    public static Regions getRegion() {
        return f6434h;
    }

    public static void setRegion(Regions regions) {
        f6434h = regions;
    }

    public static String getCredentailFile() {
        return f6438l;
    }

    public static void setCredentialFile(String str) throws IOException {
        m65833a(str);
    }

    /* renamed from: a */
    private static void m65833a(String str) throws IOException {
        final PropertiesCredentials propertiesCredentials = new PropertiesCredentials(new File(str));
        synchronized (AwsSdkMetrics.class) {
            f6431e = new AWSCredentialsProvider() { // from class: com.amazonaws.metrics.AwsSdkMetrics.1
                @Override // com.amazonaws.auth.AWSCredentialsProvider
                /* renamed from: b */
                public void mo65615b() {
                }

                @Override // com.amazonaws.auth.AWSCredentialsProvider
                /* renamed from: a */
                public AWSCredentials mo65666a() {
                    return PropertiesCredentials.this;
                }
            };
            f6438l = str;
        }
    }

    public static Integer getMetricQueueSize() {
        return f6435i;
    }

    public static void setMetricQueueSize(Integer num) {
        f6435i = num;
    }

    public static Long getQueuePollTimeoutMilli() {
        return f6436j;
    }

    public static void setQueuePollTimeoutMilli(Long l) {
        f6436j = l;
    }

    public static String getMetricNameSpace() {
        return f6437k;
    }

    public static void setMetricNameSpace(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException();
        }
        f6437k = str;
    }

    public static String getJvmMetricName() {
        return f6439m;
    }

    public static void setJvmMetricName(String str) {
        f6439m = str;
    }

    public static String getHostMetricName() {
        return f6440n;
    }

    public static void setHostMetricName(String str) {
        f6440n = str;
    }

    /* loaded from: classes2.dex */
    private static class MetricRegistry {

        /* renamed from: a */
        private final Set<MetricType> f6447a = new HashSet();

        /* renamed from: b */
        private volatile Set<MetricType> f6448b;

        MetricRegistry() {
            this.f6447a.add(AWSRequestMetrics.Field.ClientExecuteTime);
            this.f6447a.add(AWSRequestMetrics.Field.Exception);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientRetryCount);
            this.f6447a.add(AWSRequestMetrics.Field.HttpRequestTime);
            this.f6447a.add(AWSRequestMetrics.Field.RequestCount);
            this.f6447a.add(AWSRequestMetrics.Field.RetryCount);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientSendRequestTime);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientReceiveResponseTime);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientPoolAvailableCount);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientPoolLeasedCount);
            this.f6447a.add(AWSRequestMetrics.Field.HttpClientPoolPendingCount);
            this.f6447a.add(AWSServiceMetrics.HttpClientGetConnectionTime);
            m65829b();
        }

        /* renamed from: b */
        private void m65829b() {
            this.f6448b = Collections.unmodifiableSet(new HashSet(this.f6447a));
        }

        /* renamed from: a */
        public boolean m65831a(MetricType metricType) {
            boolean add;
            synchronized (this.f6447a) {
                add = this.f6447a.add(metricType);
                if (add) {
                    m65829b();
                }
            }
            return add;
        }

        /* renamed from: a */
        public <T extends MetricType> boolean m65830a(Collection<T> collection) {
            boolean addAll;
            synchronized (this.f6447a) {
                addAll = this.f6447a.addAll(collection);
                if (addAll) {
                    m65829b();
                }
            }
            return addAll;
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
            if (r3.size() == 0) goto L7;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public <T extends com.amazonaws.metrics.MetricType> void m65827b(java.util.Collection<T> r3) {
            /*
                r2 = this;
                java.util.Set<com.amazonaws.metrics.MetricType> r0 = r2.f6447a
                monitor-enter(r0)
                if (r3 == 0) goto Lb
                int r1 = r3.size()     // Catch: java.lang.Throwable -> L2b
                if (r1 != 0) goto L1b
            Lb:
                java.util.Set<com.amazonaws.metrics.MetricType> r1 = r2.f6447a     // Catch: java.lang.Throwable -> L2b
                int r1 = r1.size()     // Catch: java.lang.Throwable -> L2b
                if (r1 != 0) goto L15
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
                return
            L15:
                if (r3 != 0) goto L1b
                java.util.List r3 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L2b
            L1b:
                java.util.Set<com.amazonaws.metrics.MetricType> r1 = r2.f6447a     // Catch: java.lang.Throwable -> L2b
                r1.clear()     // Catch: java.lang.Throwable -> L2b
                boolean r3 = r2.m65830a(r3)     // Catch: java.lang.Throwable -> L2b
                if (r3 != 0) goto L29
                r2.m65829b()     // Catch: java.lang.Throwable -> L2b
            L29:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
                return
            L2b:
                r3 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.metrics.AwsSdkMetrics.MetricRegistry.m65827b(java.util.Collection):void");
        }

        /* renamed from: b */
        public boolean m65828b(MetricType metricType) {
            boolean remove;
            synchronized (this.f6447a) {
                remove = this.f6447a.remove(metricType);
                if (remove) {
                    m65829b();
                }
            }
            return remove;
        }

        /* renamed from: a */
        public Set<MetricType> m65832a() {
            return this.f6448b;
        }
    }
}
