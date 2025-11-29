package androidx.work.impl.p066b;

import androidx.room.TypeConverter;
import androidx.work.BackoffPolicy;
import androidx.work.ContentUriTriggers;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Iterator;

/* renamed from: androidx.work.impl.b.x */
/* loaded from: classes.dex */
public class WorkTypeConverters {

    /* compiled from: WorkTypeConverters.java */
    /* renamed from: androidx.work.impl.b.x$a */
    /* loaded from: classes.dex */
    public interface AbstractC1341a {

        /* renamed from: a */
        public static final int f9645a = 0;

        /* renamed from: b */
        public static final int f9646b = 1;
    }

    /* compiled from: WorkTypeConverters.java */
    /* renamed from: androidx.work.impl.b.x$b */
    /* loaded from: classes.dex */
    public interface AbstractC1342b {

        /* renamed from: a */
        public static final int f9647a = 0;

        /* renamed from: b */
        public static final int f9648b = 1;

        /* renamed from: c */
        public static final int f9649c = 2;

        /* renamed from: d */
        public static final int f9650d = 3;

        /* renamed from: e */
        public static final int f9651e = 4;
    }

    /* compiled from: WorkTypeConverters.java */
    /* renamed from: androidx.work.impl.b.x$c */
    /* loaded from: classes.dex */
    public interface AbstractC1343c {

        /* renamed from: a */
        public static final int f9652a = 0;

        /* renamed from: b */
        public static final int f9653b = 1;

        /* renamed from: c */
        public static final int f9654c = 2;

        /* renamed from: d */
        public static final int f9655d = 3;

        /* renamed from: e */
        public static final int f9656e = 4;

        /* renamed from: f */
        public static final int f9657f = 5;

        /* renamed from: g */
        public static final String f9658g = "(2, 3, 5)";
    }

    @TypeConverter
    /* renamed from: a */
    public static int m34695a(WorkInfo.State state) {
        switch (state) {
            case ENQUEUED:
                return 0;
            case RUNNING:
                return 1;
            case SUCCEEDED:
                return 2;
            case FAILED:
                return 3;
            case BLOCKED:
                return 4;
            case CANCELLED:
                return 5;
            default:
                throw new IllegalArgumentException("Could not convert " + state + " to int");
        }
    }

    @TypeConverter
    /* renamed from: a */
    public static WorkInfo.State m34698a(int i) {
        switch (i) {
            case 0:
                return WorkInfo.State.ENQUEUED;
            case 1:
                return WorkInfo.State.RUNNING;
            case 2:
                return WorkInfo.State.SUCCEEDED;
            case 3:
                return WorkInfo.State.FAILED;
            case 4:
                return WorkInfo.State.BLOCKED;
            case 5:
                return WorkInfo.State.CANCELLED;
            default:
                throw new IllegalArgumentException("Could not convert " + i + " to State");
        }
    }

    @TypeConverter
    /* renamed from: a */
    public static int m34697a(BackoffPolicy backoffPolicy) {
        switch (backoffPolicy) {
            case EXPONENTIAL:
                return 0;
            case LINEAR:
                return 1;
            default:
                throw new IllegalArgumentException("Could not convert " + backoffPolicy + " to int");
        }
    }

    @TypeConverter
    /* renamed from: b */
    public static BackoffPolicy m34692b(int i) {
        switch (i) {
            case 0:
                return BackoffPolicy.EXPONENTIAL;
            case 1:
                return BackoffPolicy.LINEAR;
            default:
                throw new IllegalArgumentException("Could not convert " + i + " to BackoffPolicy");
        }
    }

    @TypeConverter
    /* renamed from: a */
    public static int m34696a(NetworkType networkType) {
        switch (networkType) {
            case NOT_REQUIRED:
                return 0;
            case CONNECTED:
                return 1;
            case UNMETERED:
                return 2;
            case NOT_ROAMING:
                return 3;
            case METERED:
                return 4;
            default:
                throw new IllegalArgumentException("Could not convert " + networkType + " to int");
        }
    }

    @TypeConverter
    /* renamed from: c */
    public static NetworkType m34691c(int i) {
        switch (i) {
            case 0:
                return NetworkType.NOT_REQUIRED;
            case 1:
                return NetworkType.CONNECTED;
            case 2:
                return NetworkType.UNMETERED;
            case 3:
                return NetworkType.NOT_ROAMING;
            case 4:
                return NetworkType.METERED;
            default:
                throw new IllegalArgumentException("Could not convert " + i + " to NetworkType");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0067 -> B:29:0x006a). Please submit an issue!!! */
    @TypeConverter
    /* renamed from: a */
    public static byte[] m34694a(ContentUriTriggers cVar) {
        IOException e;
        boolean hasNext;
        ObjectOutputStream objectOutputStream = null;
        ObjectOutputStream objectOutputStream2 = null;
        objectOutputStream = null;
        if (cVar.m34914b() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
            objectOutputStream = objectOutputStream;
        }
        try {
            objectOutputStream.writeInt(cVar.m34914b());
            Iterator<ContentUriTriggers.C1299a> it = cVar.m34916a().iterator();
            while (true) {
                hasNext = it.hasNext();
                if (hasNext != 0) {
                    ContentUriTriggers.C1299a next = it.next();
                    objectOutputStream.writeUTF(next.m34913a().toString());
                    objectOutputStream.writeBoolean(next.m34912b());
                } else {
                    try {
                        break;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            }
            objectOutputStream.close();
            byteArrayOutputStream.close();
            objectOutputStream = hasNext;
        } catch (IOException e5) {
            e = e5;
            objectOutputStream2 = objectOutputStream;
            e.printStackTrace();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            byteArrayOutputStream.close();
            objectOutputStream = objectOutputStream2;
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0053 -> B:28:0x0056). Please submit an issue!!! */
    @androidx.room.TypeConverter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.work.ContentUriTriggers m34693a(byte[] r6) {
        /*
            androidx.work.c r0 = new androidx.work.c
            r0.<init>()
            if (r6 != 0) goto L_0x0008
            return r0
        L_0x0008:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r6)
            r6 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch: all -> 0x0039, IOException -> 0x003d
            r2.<init>(r1)     // Catch: all -> 0x0039, IOException -> 0x003d
            int r6 = r2.readInt()     // Catch: IOException -> 0x0037, all -> 0x0057
        L_0x0017:
            if (r6 <= 0) goto L_0x002b
            java.lang.String r3 = r2.readUTF()     // Catch: IOException -> 0x0037, all -> 0x0057
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: IOException -> 0x0037, all -> 0x0057
            boolean r4 = r2.readBoolean()     // Catch: IOException -> 0x0037, all -> 0x0057
            r0.m34915a(r3, r4)     // Catch: IOException -> 0x0037, all -> 0x0057
            int r6 = r6 + (-1)
            goto L_0x0017
        L_0x002b:
            r2.close()     // Catch: IOException -> 0x002f
            goto L_0x0033
        L_0x002f:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0033:
            r1.close()     // Catch: IOException -> 0x0052
            goto L_0x0056
        L_0x0037:
            r6 = move-exception
            goto L_0x0041
        L_0x0039:
            r0 = move-exception
            r2 = r6
            r6 = r0
            goto L_0x0058
        L_0x003d:
            r2 = move-exception
            r5 = r2
            r2 = r6
            r6 = r5
        L_0x0041:
            r6.printStackTrace()     // Catch: all -> 0x0057
            if (r2 == 0) goto L_0x004e
            r2.close()     // Catch: IOException -> 0x004a
            goto L_0x004e
        L_0x004a:
            r6 = move-exception
            r6.printStackTrace()
        L_0x004e:
            r1.close()     // Catch: IOException -> 0x0052
            goto L_0x0056
        L_0x0052:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0056:
            return r0
        L_0x0057:
            r6 = move-exception
        L_0x0058:
            if (r2 == 0) goto L_0x0062
            r2.close()     // Catch: IOException -> 0x005e
            goto L_0x0062
        L_0x005e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0062:
            r1.close()     // Catch: IOException -> 0x0066
            goto L_0x006a
        L_0x0066:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.p066b.WorkTypeConverters.m34693a(byte[]):androidx.work.c");
    }

    private WorkTypeConverters() {
    }
}
