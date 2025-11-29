package com.ali.auth.third.core.registry.a;

import com.ali.auth.third.core.registry.ServiceRegistration;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class a implements com.ali.auth.third.core.registry.a {

    /* renamed from: a  reason: collision with root package name */
    private Map<Class<?>, List<b>> f963a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map<ServiceRegistration, b> f964b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private ReadWriteLock f965c = new ReentrantReadWriteLock();

    /* renamed from: com.ali.auth.third.core.registry.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0049a implements ServiceRegistration {

        /* renamed from: a  reason: collision with root package name */
        private final String f966a = UUID.randomUUID().toString();

        /* renamed from: b  reason: collision with root package name */
        private com.ali.auth.third.core.registry.a f967b;

        /* renamed from: c  reason: collision with root package name */
        private Map<String, String> f968c;

        public C0049a(com.ali.auth.third.core.registry.a aVar, Map<String, String> map) {
            this.f967b = aVar;
            this.f968c = map;
        }

        /* renamed from: ًًًًٌَُُُُِّْْٖٖٜٟٜٕٜٕٕٛٗٙٝٛٞٞ٘٘ٚٔٞٓٗٚٓٞ  reason: not valid java name and contains not printable characters */
        private static int m114(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 185202009;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍٍٍََََُُُِّّْْٟٟٟٕٞٗٓٚٗٗٛٗٝٚٞٗٓٙٗٗ  reason: not valid java name and contains not printable characters */
        private static String m115(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1133));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34693));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7311));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0049a.class == obj.getClass()) {
                return this.f966a.equals(((C0049a) obj).f966a);
            }
            return false;
        }

        public int hashCode() {
            String str = this.f966a;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        @Override // com.ali.auth.third.core.registry.ServiceRegistration
        public void setProperties(Map<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!(entry.getKey() == null || entry.getValue() == null)) {
                        this.f968c.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }

        @Override // com.ali.auth.third.core.registry.ServiceRegistration
        public void unregister() {
            this.f967b.a(this);
        }
    }

    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        public Class<?>[] f969a;

        /* renamed from: b  reason: collision with root package name */
        public Object f970b;

        /* renamed from: c  reason: collision with root package name */
        public Map<String, String> f971c;

        b() {
        }

        /* renamed from: ًًًٌََُُُُِِِّْْْٕٟٕٖٔٓٙٛٝٙٗٔ٘ٙٚٗٛٗٙٔٓ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m116(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-894235825);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍُِِِِّٟٕٕٕٕٖٜٔ٘ٓٓٔٛٞ٘٘ٔٙٗٝٛٝٔ٘ٛٗٔٚ  reason: not valid java name and contains not printable characters */
        private static String m117(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32245));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62599));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26967));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* renamed from: ًٌٌٌَََُُِّّّّْٖٕٕٖٖٜٚٔ٘ٚٞٗٚ٘ٞٚٗٛٗ٘ٝٚٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m112(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 252858137;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍَََََُُُِّٟٜٖٖٟٜٟٜٜٞٚٗٞٝٝٚٗٙٓٚٓٙ٘ٚٗٔ٘  reason: not valid java name and contains not printable characters */
    private static String m113(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2866));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5694));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6266));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.core.registry.a
    public ServiceRegistration a(Class<?>[] clsArr, Object obj, Map<String, String> map) {
        if (clsArr == null || clsArr.length == 0 || obj == null) {
            throw new IllegalArgumentException(m113("ୁᙛ᠈ﾉ\u0b5bᙝ\u181f\uffdf\u0b46ᙇ᠊ﾚୁᘞ\u181bﾑୖᘞ᠓ﾑୁᙊ\u181bﾑ\u0b51ᙛᡚﾒେᙍ\u180e\uffdfଡ଼ᙑ\u180e\uffdf\u0b50ᙛᡚﾑେᙒ᠖").intern());
        }
        b bVar = new b();
        bVar.f970b = obj;
        bVar.f969a = clsArr;
        bVar.f971c = Collections.synchronizedMap(new HashMap());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!(entry.getKey() == null || entry.getValue() == null)) {
                    bVar.f971c.put(entry.getKey(), entry.getValue());
                }
            }
        }
        this.f965c.writeLock().lock();
        try {
            for (Class<?> cls : clsArr) {
                List<b> list = this.f963a.get(cls);
                if (list == null) {
                    list = new ArrayList<>(2);
                    this.f963a.put(cls, list);
                }
                list.add(bVar);
            }
            C0049a aVar = new C0049a(this, bVar.f971c);
            this.f964b.put(aVar, bVar);
            return aVar;
        } finally {
            this.f965c.writeLock().unlock();
        }
    }

    @Override // com.ali.auth.third.core.registry.a
    public Object a(ServiceRegistration serviceRegistration) {
        Class<?>[] clsArr;
        if (serviceRegistration == null) {
            return null;
        }
        this.f965c.writeLock().lock();
        try {
            b remove = this.f964b.remove(serviceRegistration);
            if (remove == null) {
                return null;
            }
            if (remove.f969a != null) {
                for (Class<?> cls : remove.f969a) {
                    List<b> list = this.f963a.get(cls);
                    Iterator<b> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next() == remove) {
                                it.remove();
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (list.size() == 0) {
                        this.f963a.remove(cls);
                    }
                }
            }
            return remove.f970b;
        } finally {
            this.f965c.writeLock().unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[Catch: all -> 0x0088, TryCatch #0 {all -> 0x0088, blocks: (B:3:0x0009, B:5:0x0014, B:10:0x001e, B:13:0x0025, B:14:0x0029, B:16:0x002f, B:17:0x003e, B:19:0x0044, B:21:0x0058, B:25:0x0065, B:26:0x0067, B:31:0x007f), top: B:35:0x0009 }] */
    @Override // com.ali.auth.third.core.registry.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T a(java.lang.Class<T> r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            r9 = this;
            java.util.concurrent.locks.ReadWriteLock r0 = r9.f965c
            java.util.concurrent.locks.Lock r0 = r0.readLock()
            r0.lock()
            java.util.Map<java.lang.Class<?>, java.util.List<com.ali.auth.third.core.registry.a.a$b>> r0 = r9.f963a     // Catch: all -> 0x0088
            java.lang.Object r0 = r0.get(r10)     // Catch: all -> 0x0088
            java.util.List r0 = (java.util.List) r0     // Catch: all -> 0x0088
            r1 = 0
            if (r0 == 0) goto L_0x0075
            int r2 = r0.size()     // Catch: all -> 0x0088
            if (r2 != 0) goto L_0x001b
            goto L_0x0075
        L_0x001b:
            r2 = 0
            if (r11 == 0) goto L_0x007f
            int r3 = r11.size()     // Catch: all -> 0x0088
            if (r3 != 0) goto L_0x0025
            goto L_0x007f
        L_0x0025:
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0088
        L_0x0029:
            boolean r3 = r0.hasNext()     // Catch: all -> 0x0088
            if (r3 == 0) goto L_0x0075
            java.lang.Object r3 = r0.next()     // Catch: all -> 0x0088
            com.ali.auth.third.core.registry.a.a$b r3 = (com.ali.auth.third.core.registry.a.a.b) r3     // Catch: all -> 0x0088
            r4 = 1
            java.util.Set r5 = r11.entrySet()     // Catch: all -> 0x0088
            java.util.Iterator r5 = r5.iterator()     // Catch: all -> 0x0088
        L_0x003e:
            boolean r6 = r5.hasNext()     // Catch: all -> 0x0088
            if (r6 == 0) goto L_0x0063
            java.lang.Object r6 = r5.next()     // Catch: all -> 0x0088
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: all -> 0x0088
            java.util.Map<java.lang.String, java.lang.String> r7 = r3.f971c     // Catch: all -> 0x0088
            java.lang.Object r8 = r6.getKey()     // Catch: all -> 0x0088
            java.lang.Object r7 = r7.get(r8)     // Catch: all -> 0x0088
            java.lang.String r7 = (java.lang.String) r7     // Catch: all -> 0x0088
            if (r7 == 0) goto L_0x0062
            java.lang.Object r6 = r6.getValue()     // Catch: all -> 0x0088
            boolean r6 = r7.equals(r6)     // Catch: all -> 0x0088
            if (r6 != 0) goto L_0x003e
        L_0x0062:
            r4 = 0
        L_0x0063:
            if (r4 == 0) goto L_0x0029
            java.lang.Object r11 = r3.f970b     // Catch: all -> 0x0088
        L_0x0067:
            java.lang.Object r10 = r10.cast(r11)     // Catch: all -> 0x0088
            java.util.concurrent.locks.ReadWriteLock r11 = r9.f965c
            java.util.concurrent.locks.Lock r11 = r11.readLock()
            r11.unlock()
            return r10
        L_0x0075:
            java.util.concurrent.locks.ReadWriteLock r10 = r9.f965c
            java.util.concurrent.locks.Lock r10 = r10.readLock()
            r10.unlock()
            return r1
        L_0x007f:
            java.lang.Object r11 = r0.get(r2)     // Catch: all -> 0x0088
            com.ali.auth.third.core.registry.a.a$b r11 = (com.ali.auth.third.core.registry.a.a.b) r11     // Catch: all -> 0x0088
            java.lang.Object r11 = r11.f970b     // Catch: all -> 0x0088
            goto L_0x0067
        L_0x0088:
            r10 = move-exception
            java.util.concurrent.locks.ReadWriteLock r11 = r9.f965c
            java.util.concurrent.locks.Lock r11 = r11.readLock()
            r11.unlock()
            goto L_0x0094
        L_0x0093:
            throw r10
        L_0x0094:
            goto L_0x0093
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.registry.a.a.a(java.lang.Class, java.util.Map):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:3:0x0009, B:5:0x0014, B:9:0x001e, B:12:0x0025, B:13:0x0032, B:15:0x0038, B:16:0x0046, B:18:0x004c, B:20:0x0060, B:25:0x006f, B:26:0x0079, B:29:0x0091, B:31:0x00a1, B:35:0x00bc), top: B:39:0x0009 }] */
    @Override // com.ali.auth.third.core.registry.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T[] b(java.lang.Class<T> r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            r8 = this;
            java.util.concurrent.locks.ReadWriteLock r0 = r8.f965c
            java.util.concurrent.locks.Lock r0 = r0.readLock()
            r0.lock()
            java.util.Map<java.lang.Class<?>, java.util.List<com.ali.auth.third.core.registry.a.a$b>> r0 = r8.f963a     // Catch: all -> 0x00c3
            java.lang.Object r0 = r0.get(r9)     // Catch: all -> 0x00c3
            java.util.List r0 = (java.util.List) r0     // Catch: all -> 0x00c3
            r1 = 0
            if (r0 == 0) goto L_0x00bc
            int r2 = r0.size()     // Catch: all -> 0x00c3
            if (r2 != 0) goto L_0x001c
            goto L_0x00bc
        L_0x001c:
            if (r10 == 0) goto L_0x0091
            int r2 = r10.size()     // Catch: all -> 0x00c3
            if (r2 != 0) goto L_0x0025
            goto L_0x0091
        L_0x0025:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: all -> 0x00c3
            int r3 = r0.size()     // Catch: all -> 0x00c3
            r2.<init>(r3)     // Catch: all -> 0x00c3
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x00c3
        L_0x0032:
            boolean r3 = r0.hasNext()     // Catch: all -> 0x00c3
            if (r3 == 0) goto L_0x0079
            java.lang.Object r3 = r0.next()     // Catch: all -> 0x00c3
            com.ali.auth.third.core.registry.a.a$b r3 = (com.ali.auth.third.core.registry.a.a.b) r3     // Catch: all -> 0x00c3
            java.util.Set r4 = r10.entrySet()     // Catch: all -> 0x00c3
            java.util.Iterator r4 = r4.iterator()     // Catch: all -> 0x00c3
        L_0x0046:
            boolean r5 = r4.hasNext()     // Catch: all -> 0x00c3
            if (r5 == 0) goto L_0x006c
            java.lang.Object r5 = r4.next()     // Catch: all -> 0x00c3
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: all -> 0x00c3
            java.util.Map<java.lang.String, java.lang.String> r6 = r3.f971c     // Catch: all -> 0x00c3
            java.lang.Object r7 = r5.getKey()     // Catch: all -> 0x00c3
            java.lang.Object r6 = r6.get(r7)     // Catch: all -> 0x00c3
            java.lang.String r6 = (java.lang.String) r6     // Catch: all -> 0x00c3
            if (r6 == 0) goto L_0x006a
            java.lang.Object r5 = r5.getValue()     // Catch: all -> 0x00c3
            boolean r5 = r6.equals(r5)     // Catch: all -> 0x00c3
            if (r5 != 0) goto L_0x0046
        L_0x006a:
            r4 = 0
            goto L_0x006d
        L_0x006c:
            r4 = 1
        L_0x006d:
            if (r4 == 0) goto L_0x0032
            java.lang.Object r3 = r3.f970b     // Catch: all -> 0x00c3
            java.lang.Object r3 = r9.cast(r3)     // Catch: all -> 0x00c3
            r2.add(r3)     // Catch: all -> 0x00c3
            goto L_0x0032
        L_0x0079:
            int r10 = r2.size()     // Catch: all -> 0x00c3
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r9, r10)     // Catch: all -> 0x00c3
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch: all -> 0x00c3
            java.lang.Object[] r9 = r2.toArray(r9)     // Catch: all -> 0x00c3
        L_0x0087:
            java.util.concurrent.locks.ReadWriteLock r10 = r8.f965c
            java.util.concurrent.locks.Lock r10 = r10.readLock()
            r10.unlock()
            return r9
        L_0x0091:
            int r10 = r0.size()     // Catch: all -> 0x00c3
            java.lang.Object r10 = java.lang.reflect.Array.newInstance(r9, r10)     // Catch: all -> 0x00c3
            java.lang.Object[] r10 = (java.lang.Object[]) r10     // Catch: all -> 0x00c3
            int r2 = r0.size()     // Catch: all -> 0x00c3
        L_0x009f:
            if (r1 >= r2) goto L_0x00b2
            java.lang.Object r3 = r0.get(r1)     // Catch: all -> 0x00c3
            com.ali.auth.third.core.registry.a.a$b r3 = (com.ali.auth.third.core.registry.a.a.b) r3     // Catch: all -> 0x00c3
            java.lang.Object r3 = r3.f970b     // Catch: all -> 0x00c3
            java.lang.Object r3 = r9.cast(r3)     // Catch: all -> 0x00c3
            r10[r1] = r3     // Catch: all -> 0x00c3
            int r1 = r1 + 1
            goto L_0x009f
        L_0x00b2:
            java.util.concurrent.locks.ReadWriteLock r9 = r8.f965c
            java.util.concurrent.locks.Lock r9 = r9.readLock()
            r9.unlock()
            return r10
        L_0x00bc:
            java.lang.Object r9 = java.lang.reflect.Array.newInstance(r9, r1)     // Catch: all -> 0x00c3
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch: all -> 0x00c3
            goto L_0x0087
        L_0x00c3:
            r9 = move-exception
            java.util.concurrent.locks.ReadWriteLock r10 = r8.f965c
            java.util.concurrent.locks.Lock r10 = r10.readLock()
            r10.unlock()
            goto L_0x00cf
        L_0x00ce:
            throw r9
        L_0x00cf:
            goto L_0x00ce
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ali.auth.third.core.registry.a.a.b(java.lang.Class, java.util.Map):java.lang.Object[]");
    }
}
