package com.amazonaws.metrics;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSServiceMetrics;
import e.a.j.d;
import e.a.j.q;
import e.a.p.c;
import e.a.p.e;
import e.a.p.f;
import e.a.p.h;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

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
    public static final b REGISTRY;
    public static final String USE_SINGLE_METRIC_NAMESPACE = "useSingleMetricNamespace";
    public static volatile String credentialFile;
    public static volatile d credentialProvider;
    public static boolean dirtyEnabling;
    public static volatile String hostMetricName;
    public static volatile String jvmMetricName;
    public static volatile boolean machineMetricsExcluded;
    public static volatile c mc;
    public static volatile String metricNameSpace;
    public static volatile Integer metricQueueSize;
    public static volatile boolean perHostMetricsIncluded;
    public static volatile Long queuePollTimeoutMilli;
    public static volatile Regions region;
    public static volatile boolean singleMetricNamespace;

    /* loaded from: classes.dex */
    public static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ q f106a;

        public a(q qVar) {
            this.f106a = qVar;
        }

        @Override // e.a.j.d
        public e.a.j.c getCredentials() {
            return this.f106a;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final Set<e> f107a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        public volatile Set<e> f108b;

        public b() {
            this.f107a.add(AWSRequestMetrics.Field.ClientExecuteTime);
            this.f107a.add(AWSRequestMetrics.Field.Exception);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientRetryCount);
            this.f107a.add(AWSRequestMetrics.Field.HttpRequestTime);
            this.f107a.add(AWSRequestMetrics.Field.RequestCount);
            this.f107a.add(AWSRequestMetrics.Field.RetryCount);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientSendRequestTime);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientReceiveResponseTime);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientPoolAvailableCount);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientPoolLeasedCount);
            this.f107a.add(AWSRequestMetrics.Field.HttpClientPoolPendingCount);
            this.f107a.add(AWSServiceMetrics.HttpClientGetConnectionTime);
            b();
        }

        public boolean a(e eVar) {
            boolean add;
            synchronized (this.f107a) {
                add = this.f107a.add(eVar);
                if (add) {
                    b();
                }
            }
            return add;
        }

        public final void b() {
            this.f108b = Collections.unmodifiableSet(new HashSet(this.f107a));
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
            if (r3.size() == 0) goto L_0x000b;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public <T extends e.a.p.e> void b(java.util.Collection<T> r3) {
            /*
                r2 = this;
                java.util.Set<e.a.p.e> r0 = r2.f107a
                monitor-enter(r0)
                if (r3 == 0) goto L_0x000b
                int r1 = r3.size()     // Catch: all -> 0x002b
                if (r1 != 0) goto L_0x001b
            L_0x000b:
                java.util.Set<e.a.p.e> r1 = r2.f107a     // Catch: all -> 0x002b
                int r1 = r1.size()     // Catch: all -> 0x002b
                if (r1 != 0) goto L_0x0015
                monitor-exit(r0)     // Catch: all -> 0x002b
                return
            L_0x0015:
                if (r3 != 0) goto L_0x001b
                java.util.List r3 = java.util.Collections.emptyList()     // Catch: all -> 0x002b
            L_0x001b:
                java.util.Set<e.a.p.e> r1 = r2.f107a     // Catch: all -> 0x002b
                r1.clear()     // Catch: all -> 0x002b
                boolean r3 = r2.a(r3)     // Catch: all -> 0x002b
                if (r3 != 0) goto L_0x0029
                r2.b()     // Catch: all -> 0x002b
            L_0x0029:
                monitor-exit(r0)     // Catch: all -> 0x002b
                return
            L_0x002b:
                r3 = move-exception
                monitor-exit(r0)     // Catch: all -> 0x002b
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.metrics.AwsSdkMetrics.b.b(java.util.Collection):void");
        }

        public <T extends e> boolean a(Collection<T> collection) {
            boolean addAll;
            synchronized (this.f107a) {
                addAll = this.f107a.addAll(collection);
                if (addAll) {
                    b();
                }
            }
            return addAll;
        }

        public Set<e> a() {
            return this.f108b;
        }

        public boolean b(e eVar) {
            boolean remove;
            synchronized (this.f107a) {
                remove = this.f107a.remove(eVar);
                if (remove) {
                    b();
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
                                LogFactory.a(AwsSdkMetrics.class).a("Ignoring unrecognized parameter: " + trim);
                            }
                        } catch (Exception e2) {
                            LogFactory.a(AwsSdkMetrics.class).a("Ignoring failure", e2);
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
        REGISTRY = new b();
    }

    public static boolean add(e eVar) {
        if (eVar == null) {
            return false;
        }
        return REGISTRY.a(eVar);
    }

    public static <T extends e> boolean addAll(Collection<T> collection) {
        if (collection == null || collection.size() == 0) {
            return false;
        }
        return REGISTRY.a(collection);
    }

    public static void disableMetrics() {
        setMetricCollector(c.f7650a);
    }

    public static synchronized boolean enableDefaultMetrics() {
        synchronized (AwsSdkMetrics.class) {
            if (mc == null || !mc.c()) {
                if (!dirtyEnabling) {
                    dirtyEnabling = true;
                    try {
                        c a2 = ((c.b) Class.forName(DEFAULT_METRIC_COLLECTOR_FACTORY).newInstance()).a();
                        if (a2 != null) {
                            setMetricCollector(a2);
                            dirtyEnabling = false;
                            return true;
                        }
                    } catch (Exception e2) {
                        LogFactory.a(AwsSdkMetrics.class).b("Failed to enable the default metrics", e2);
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

    public static d getCredentialProvider() {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if (stackTraceElement.getClassName().equals(DEFAULT_METRIC_COLLECTOR_FACTORY)) {
                return credentialProvider;
            }
        }
        SecurityException securityException = new SecurityException();
        LogFactory.a(AwsSdkMetrics.class).b("Illegal attempt to access the credential provider", securityException);
        throw securityException;
    }

    public static String getHostMetricName() {
        return hostMetricName;
    }

    public static c getInternalMetricCollector() {
        return mc;
    }

    public static String getJvmMetricName() {
        return jvmMetricName;
    }

    public static <T extends c> T getMetricCollector() {
        if (mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return mc == null ? (T) c.f7650a : (T) mc;
    }

    public static String getMetricNameSpace() {
        return metricNameSpace;
    }

    public static Integer getMetricQueueSize() {
        return metricQueueSize;
    }

    public static Set<e> getPredefinedMetrics() {
        return REGISTRY.a();
    }

    public static Long getQueuePollTimeoutMilli() {
        return queuePollTimeoutMilli;
    }

    public static Regions getRegion() {
        return region;
    }

    public static <T extends f> T getRequestMetricCollector() {
        if (mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return mc == null ? (T) f.f7652a : (T) mc.a();
    }

    public static <T extends h> T getServiceMetricCollector() {
        if (mc == null && isDefaultMetricsEnabled()) {
            enableDefaultMetrics();
        }
        return mc == null ? (T) h.f7653a : (T) mc.b();
    }

    public static boolean isDefaultMetricsEnabled() {
        return DEFAULT_METRICS_ENABLED;
    }

    public static boolean isMachineMetricExcluded() {
        return machineMetricsExcluded;
    }

    public static boolean isMetricsEnabled() {
        c cVar = mc;
        return cVar != null && cVar.c();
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

    public static boolean remove(e eVar) {
        if (eVar == null) {
            return false;
        }
        return REGISTRY.b(eVar);
    }

    public static <T extends e> void set(Collection<T> collection) {
        REGISTRY.b(collection);
    }

    public static void setCredentialFile(String str) throws IOException {
        setCredentialFile0(str);
    }

    public static void setCredentialFile0(String str) throws IOException {
        q qVar = new q(new File(str));
        synchronized (AwsSdkMetrics.class) {
            credentialProvider = new a(qVar);
            credentialFile = str;
        }
    }

    public static synchronized void setCredentialProvider(d dVar) {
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

    public static synchronized void setMetricCollector(c cVar) {
        synchronized (AwsSdkMetrics.class) {
            c cVar2 = mc;
            mc = cVar;
            if (cVar2 != null) {
                cVar2.d();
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
