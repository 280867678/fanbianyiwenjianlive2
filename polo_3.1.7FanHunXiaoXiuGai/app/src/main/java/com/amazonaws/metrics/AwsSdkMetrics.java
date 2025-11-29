package com.amazonaws.metrics;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSServiceMetrics;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.AWSCredentialsProvider;
import p067e.p068a.p069j.PropertiesCredentials;
import p067e.p068a.p076p.MetricCollector;
import p067e.p068a.p076p.MetricType;
import p067e.p068a.p076p.RequestMetricCollector;
import p067e.p068a.p076p.ServiceMetricCollector;

/* loaded from: classes.dex */
public enum AwsSdkMetrics {
    ;
    
    public static final String AWS_CREDENTAIL_PROPERTIES_FILE = "credentialFile";
    public static final String CLOUDWATCH_REGION = "cloudwatchRegion";
    public static final boolean DEFAULT_METRICS_ENABLED;
    public static final String DEFAULT_METRIC_COLLECTOR_FACTORY = "com.amazonaws.metrics.internal.cloudwatch.DefaultMetricCollectorFactory";
    public static final String DEFAULT_METRIC_NAMESPACE = "AWSSDK/Java";
    public static final String EXCLUDE_MACHINE_METRICS = "excludeMachineMetrics";
    public static final String HOST_METRIC_NAME = "hostMetricName";
    public static final String INCLUDE_PER_HOST_METRICS = "includePerHostMetrics";
    public static final String JVM_METRIC_NAME = "jvmMetricName";
    public static final String MBEAN_OBJECT_NAME = "com.amazonaws.management:type=" + AwsSdkMetrics.class.getSimpleName();
    public static final String METRIC_NAME_SPACE = "metricNameSpace";
    public static final String METRIC_QUEUE_SIZE = "metricQueueSize";
    public static final String QUEUE_POLL_TIMEOUT_MILLI = "getQueuePollTimeoutMilli";
    public static final int QUEUE_POLL_TIMEOUT_MILLI_MINUMUM = 1000;
    public static final C0564b REGISTRY;
    public static final String USE_SINGLE_METRIC_NAMESPACE = "useSingleMetricNamespace";
    public static volatile String credentialFile;
    public static volatile AWSCredentialsProvider credentialProvider;
    public static boolean dirtyEnabling;
    public static volatile String hostMetricName;
    public static volatile String jvmMetricName;
    public static volatile boolean machineMetricsExcluded;

    /* renamed from: mc */
    public static volatile MetricCollector f252mc;
    public static volatile String metricNameSpace;
    public static volatile Integer metricQueueSize;
    public static volatile boolean perHostMetricsIncluded;
    public static volatile Long queuePollTimeoutMilli;
    public static volatile Regions region;
    public static volatile boolean singleMetricNamespace;

    /* renamed from: com.amazonaws.metrics.AwsSdkMetrics$a */
    /* loaded from: classes.dex */
    public static class C0563a implements AWSCredentialsProvider {

        /* renamed from: a */
        public final /* synthetic */ PropertiesCredentials f253a;

        public C0563a(PropertiesCredentials qVar) {
            this.f253a = qVar;
        }

        @Override // p067e.p068a.p069j.AWSCredentialsProvider
        public AWSCredentials getCredentials() {
            return this.f253a;
        }
    }

    /* renamed from: com.amazonaws.metrics.AwsSdkMetrics$b */
    /* loaded from: classes.dex */
    public static class C0564b {

        /* renamed from: a */
        public final Set<MetricType> f254a = new HashSet();

        /* renamed from: b */
        public volatile Set<MetricType> f255b;

        public C0564b() {
            this.f254a.add(AWSRequestMetrics.Field.ClientExecuteTime);
            this.f254a.add(AWSRequestMetrics.Field.Exception);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientRetryCount);
            this.f254a.add(AWSRequestMetrics.Field.HttpRequestTime);
            this.f254a.add(AWSRequestMetrics.Field.RequestCount);
            this.f254a.add(AWSRequestMetrics.Field.RetryCount);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientSendRequestTime);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientReceiveResponseTime);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientPoolAvailableCount);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientPoolLeasedCount);
            this.f254a.add(AWSRequestMetrics.Field.HttpClientPoolPendingCount);
            this.f254a.add(AWSServiceMetrics.HttpClientGetConnectionTime);
            m21437b();
        }

        /* renamed from: a */
        public boolean m21439a(MetricType eVar) {
            boolean add;
            synchronized (this.f254a) {
                add = this.f254a.add(eVar);
                if (add) {
                    m21437b();
                }
            }
            return add;
        }

        /* renamed from: b */
        public final void m21437b() {
            this.f255b = Collections.unmodifiableSet(new HashSet(this.f254a));
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
            if (r3.size() == 0) goto L_0x000b;
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public <T extends p067e.p068a.p076p.MetricType> void m21435b(java.util.Collection<T> r3) {
            /*
                r2 = this;
                java.util.Set<e.a.p.e> r0 = r2.f254a
                monitor-enter(r0)
                if (r3 == 0) goto L_0x000b
                int r1 = r3.size()     // Catch: all -> 0x002b
                if (r1 != 0) goto L_0x001b
            L_0x000b:
                java.util.Set<e.a.p.e> r1 = r2.f254a     // Catch: all -> 0x002b
                int r1 = r1.size()     // Catch: all -> 0x002b
                if (r1 != 0) goto L_0x0015
                monitor-exit(r0)     // Catch: all -> 0x002b
                return
            L_0x0015:
                if (r3 != 0) goto L_0x001b
                java.util.List r3 = java.util.Collections.emptyList()     // Catch: all -> 0x002b
            L_0x001b:
                java.util.Set<e.a.p.e> r1 = r2.f254a     // Catch: all -> 0x002b
                r1.clear()     // Catch: all -> 0x002b
                boolean r3 = r2.m21438a(r3)     // Catch: all -> 0x002b
                if (r3 != 0) goto L_0x0029
                r2.m21437b()     // Catch: all -> 0x002b
            L_0x0029:
                monitor-exit(r0)     // Catch: all -> 0x002b
                return
            L_0x002b:
                r3 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x002b
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.metrics.AwsSdkMetrics.C0564b.m21435b(java.util.Collection):void");
        }

        /* renamed from: a */
        public <T extends MetricType> boolean m21438a(Collection<T> collection) {
            boolean addAll;
            synchronized (this.f254a) {
                addAll = this.f254a.addAll(collection);
                if (addAll) {
                    m21437b();
                }
            }
            return addAll;
        }

        /* renamed from: a */
        public Set<MetricType> m21440a() {
            return this.f255b;
        }

        /* renamed from: b */
        public boolean m21436b(MetricType eVar) {
            boolean remove;
            synchronized (this.f254a) {
                remove = this.f254a.remove(eVar);
                if (remove) {
                    m21437b();
                }
            }
            return remove;
        }
    }

    static {
        metricNameSpace = DEFAULT_METRIC_NAMESPACE;
        String property = System.getProperty("com.amazonaws.sdk.enableDefaultMetrics");
        DEFAULT_METRICS_ENABLED = property != null;
        if (DEFAULT_METRICS_ENABLED) {
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (String str : property.split(",")) {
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
                                setCredentialFile0(trim3);
                            } else if (CLOUDWATCH_REGION.equals(trim2)) {
                                region = Regions.fromName(trim3);
                            } else if (METRIC_QUEUE_SIZE.equals(trim2)) {
                                Integer num = new Integer(trim3);
                                if (num.intValue() >= 1) {
                                    metricQueueSize = num;
                                } else {
                                    throw new IllegalArgumentException("metricQueueSize must be at least 1");
                                }
                            } else if (QUEUE_POLL_TIMEOUT_MILLI.equals(trim2)) {
                                Long l = new Long(trim3);
                                if (l.intValue() >= 1000) {
                                    queuePollTimeoutMilli = l;
                                } else {
                                    throw new IllegalArgumentException("getQueuePollTimeoutMilli must be at least 1000");
                                }
                            } else if (METRIC_NAME_SPACE.equals(trim2)) {
                                metricNameSpace = trim3;
                            } else if (JVM_METRIC_NAME.equals(trim2)) {
                                jvmMetricName = trim3;
                            } else if (HOST_METRIC_NAME.equals(trim2)) {
                                hostMetricName = trim3;
                            } else {
                                LogFactory.m21444a(AwsSdkMetrics.class).mo10792a("Ignoring unrecognized parameter: " + trim);
                            }
                        } catch (Exception e) {
                            LogFactory.m21444a(AwsSdkMetrics.class).mo10791a("Ignoring failure", e);
                        }
                    } else {
                        continue;
                    }
                } else {
                    z3 = true;
                }
            }
            machineMetricsExcluded = z;
            perHostMetricsIncluded = z2;
            singleMetricNamespace = z3;
        }
        REGISTRY = new C0564b();
    }

    public static boolean add(MetricType eVar) {
        if (eVar == null) {
            return false;
        }
        return REGISTRY.m21439a(eVar);
    }

    public static <T extends MetricType> boolean addAll(Collection<T> collection) {
        if (collection == null || collection.size() == 0) {
            return false;
        }
        return REGISTRY.m21438a(collection);
    }

    public static void disableMetrics() {
        setMetricCollector(MetricCollector.f11870a);
    }

    public static synchronized boolean enableDefaultMetrics() {
        synchronized (AwsSdkMetrics.class) {
            if (f252mc == null || !f252mc.mo10773c()) {
                if (!dirtyEnabling) {
                    dirtyEnabling = true;
                    try {
                        MetricCollector a = ((MetricCollector.AbstractC3922b) Class.forName(DEFAULT_METRIC_COLLECTOR_FACTORY).newInstance()).m10771a();
                        if (a != null) {
                            setMetricCollector(a);
                            dirtyEnabling = false;
                            return true;
                        }
                    } catch (Exception e) {
                        LogFactory.m21444a(AwsSdkMetrics.class).mo10788b("Failed to enable the default metrics", e);
                    }
                    dirtyEnabling = false;
                } else {
                    throw new IllegalStateException("Reentrancy is not allowed");
                }
            }
            return false;
        }
    }

    public static String getCredentailFile() {
        return credentialFile;
    }

    public static AWSCredentialsProvider getCredentialProvider() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement.getClassName().equals(DEFAULT_METRIC_COLLECTOR_FACTORY)) {
                return credentialProvider;
            }
        }
        SecurityException securityException = new SecurityException();
        LogFactory.m21444a(AwsSdkMetrics.class).mo10788b("Illegal attempt to access the credential provider", securityException);
        throw securityException;
    }

    public static String getHostMetricName() {
        return hostMetricName;
    }

    public static MetricCollector getInternalMetricCollector() {
        return f252mc;
    }

    public static String getJvmMetricName() {
        return jvmMetricName;
    }

    public static <T extends MetricCollector> T getMetricCollector() {
        if (f252mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f252mc == null ? (T) MetricCollector.f11870a : (T) f252mc;
    }

    public static String getMetricNameSpace() {
        return metricNameSpace;
    }

    public static Integer getMetricQueueSize() {
        return metricQueueSize;
    }

    public static Set<MetricType> getPredefinedMetrics() {
        return REGISTRY.m21440a();
    }

    public static Long getQueuePollTimeoutMilli() {
        return queuePollTimeoutMilli;
    }

    public static Regions getRegion() {
        return region;
    }

    public static <T extends RequestMetricCollector> T getRequestMetricCollector() {
        if (f252mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f252mc == null ? (T) RequestMetricCollector.f11872a : (T) f252mc.mo10775a();
    }

    public static <T extends ServiceMetricCollector> T getServiceMetricCollector() {
        if (f252mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return f252mc == null ? (T) ServiceMetricCollector.f11873a : (T) f252mc.mo10774b();
    }

    public static boolean isDefaultMetricsEnabled() {
        return DEFAULT_METRICS_ENABLED;
    }

    public static boolean isMachineMetricExcluded() {
        return machineMetricsExcluded;
    }

    public static boolean isMetricsEnabled() {
        MetricCollector cVar = f252mc;
        return cVar != null && cVar.mo10773c();
    }

    public static boolean isPerHostMetricEnabled() {
        if (perHostMetricsIncluded) {
            return true;
        }
        String str = hostMetricName;
        return (str == null ? "" : str.trim()).length() > 0;
    }

    public static boolean isPerHostMetricIncluded() {
        return perHostMetricsIncluded;
    }

    public static boolean isSingleMetricNamespace() {
        return singleMetricNamespace;
    }

    public static boolean remove(MetricType eVar) {
        if (eVar == null) {
            return false;
        }
        return REGISTRY.m21436b(eVar);
    }

    public static <T extends MetricType> void set(Collection<T> collection) {
        REGISTRY.m21435b(collection);
    }

    public static void setCredentialFile(String str) throws IOException {
        setCredentialFile0(str);
    }

    public static void setCredentialFile0(String str) throws IOException {
        PropertiesCredentials qVar = new PropertiesCredentials(new File(str));
        synchronized (AwsSdkMetrics.class) {
            credentialProvider = new C0563a(qVar);
            credentialFile = str;
        }
    }

    public static synchronized void setCredentialProvider(AWSCredentialsProvider dVar) {
        synchronized (AwsSdkMetrics.class) {
            credentialProvider = dVar;
        }
    }

    public static void setHostMetricName(String str) {
        hostMetricName = str;
    }

    public static void setJvmMetricName(String str) {
        jvmMetricName = str;
    }

    public static void setMachineMetricsExcluded(boolean z) {
        machineMetricsExcluded = z;
    }

    public static synchronized void setMetricCollector(MetricCollector cVar) {
        synchronized (AwsSdkMetrics.class) {
            MetricCollector cVar2 = f252mc;
            f252mc = cVar;
            if (cVar2 != null) {
                cVar2.mo10772d();
            }
        }
    }

    public static void setMetricNameSpace(String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException();
        }
        metricNameSpace = str;
    }

    public static void setMetricQueueSize(Integer num) {
        metricQueueSize = num;
    }

    public static void setPerHostMetricsIncluded(boolean z) {
        perHostMetricsIncluded = z;
    }

    public static void setQueuePollTimeoutMilli(Long l) {
        queuePollTimeoutMilli = l;
    }

    public static void setRegion(Regions regions) {
        region = regions;
    }

    public static void setSingleMetricNamespace(boolean z) {
        singleMetricNamespace = z;
    }
}
