package com.bytedance.embed_device_register;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_bdtracker.bt;
import com.bytedance.embed_device_register.g;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class e {

    /* renamed from: c  reason: collision with root package name */
    private static final String f1235c = e.class.getSimpleName() + m539("≑").intern();

    /* renamed from: d  reason: collision with root package name */
    private static volatile e f1236d;

    /* renamed from: a  reason: collision with root package name */
    private c f1237a;

    /* renamed from: b  reason: collision with root package name */
    private g.c f1238b;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SharedPreferences f1239a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f1240b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f1241c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f1242d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.embed_device_register.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0056a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ h f1244a;

            RunnableC0056a(h hVar) {
                this.f1244a = hVar;
            }

            /* renamed from: ًًًٌٍٍٍََُّْْٖٟٖٖٖٖٜٖٟٜٙٔٞٓٔ٘ٚ٘ٝٔٙٚٗٞٛٛ٘  reason: not valid java name and contains not printable characters */
            private static String m543(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 50748));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 56255));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 35072));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌُُِّْْْْْْٜٜٖٖٜٕٜٖٕٝٞٞٞٗٚٝٞٗٛ٘ٙٙٔٞٓٛٝٗ  reason: not valid java name and contains not printable characters */
            private static int m544(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 456620215;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f1237a = ((c.a) this.f1244a.f1276a).a();
                com.bytedance.embed_device_register.c.a(m543("왨\udbcd襡ﾜ왗\udbda襲ﾻ왎").intern(), e.f1235c + m543("왉\udbcf襤ﾞ왈\udbda褺\uffdf").intern() + e.this.f1237a.b());
                if (e.this.f1238b != null) {
                    e.this.f1238b.a(e.this.f1237a);
                }
            }
        }

        a(SharedPreferences sharedPreferences, h hVar, Context context, Context context2) {
            this.f1239a = sharedPreferences;
            this.f1240b = hVar;
            this.f1241c = context;
            this.f1242d = context2;
        }

        private void a(h<c.a> hVar) {
            if (hVar.f1276a != null) {
                d.a(m541("濒밍壪ﾜ濭밚壹ﾻ濴뱒壾ﾏ濢밞壿ﾚ").intern(), new RunnableC0056a(hVar));
            }
        }

        /* renamed from: ًًٌٌٌٌٌٌٍٍٍٍُُّّْْٟٜٖٜٖٙٝ٘٘ٓٞٛٓٛٞٞٔٛٙ٘٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m541(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28550));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48255));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22667));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍَُِِِّّّْٕٟٕٜٕٟٕٕٕ٘ٞٞٛٙٔٛٛٚٙٓٞٓٗٓ٘  reason: not valid java name and contains not printable characters */
        private static int m542(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 484088903;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, com.bytedance.embed_device_register.e$c$a] */
        /* JADX WARN: Type inference failed for: r1v4, types: [T, com.bytedance.embed_device_register.e$c$a] */
        /* JADX WARN: Unknown variable types count: 2 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r8 = this;
                android.content.SharedPreferences r0 = r8.f1239a
                java.lang.String r1 = ""
                java.lang.String r2 = "濩밞壢ﾛ濙밍壮ﾎ濙밖壯"
                java.lang.String r2 = m541(r2)
                java.lang.String r2 = r2.intern()
                java.lang.String r0 = r0.getString(r2, r1)
                boolean r3 = android.text.TextUtils.isEmpty(r0)
                if (r3 == 0) goto L_0x002d
                java.util.UUID r0 = java.util.UUID.randomUUID()
                java.lang.String r0 = r0.toString()
                android.content.SharedPreferences r3 = r8.f1239a
                android.content.SharedPreferences$Editor r3 = r3.edit()
                android.content.SharedPreferences$Editor r2 = r3.putString(r2, r0)
                r2.apply()
            L_0x002d:
                android.content.SharedPreferences r2 = r8.f1239a
                r3 = 0
                java.lang.String r4 = "濩밞壢ﾛ濙밎壾ﾚ濴밆壔ﾗ濫밌壔ﾋ濯밒壮ﾌ"
                java.lang.String r4 = m541(r4)
                java.lang.String r4 = r4.intern()
                int r2 = r2.getInt(r4, r3)
                android.content.SharedPreferences r3 = r8.f1239a
                java.lang.String r5 = "濩밞壢ﾛ濙밓壪ﾌ濲밠壸ﾊ濥발壮ﾌ濵밠壺ﾊ濣밍売ﾠ濩밞壢ﾛ"
                java.lang.String r5 = m541(r5)
                java.lang.String r5 = r5.intern()
                java.lang.String r1 = r3.getString(r5, r1)
                com.bytedance.embed_device_register.e$c$a r1 = com.bytedance.embed_device_register.e.c.a.d(r1)
                boolean r3 = r1.b()
                java.lang.String r6 = "濒밍壪ﾜ濭밚壹ﾻ濴"
                java.lang.String r6 = m541(r6)
                java.lang.String r6 = r6.intern()
                if (r3 == 0) goto L_0x0094
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r7 = com.bytedance.embed_device_register.e.b()
                r3.append(r7)
                java.lang.String r7 = "濠밍壤ﾒ濌밌壤ﾑ澨밖壸ﾰ濧밖壯ﾩ濧밓壢ﾛ澮뱖墶ﾋ濴밊壮ￓ澦밐壪ﾖ濢뱂"
                java.lang.String r7 = m541(r7)
                java.lang.String r7 = r7.intern()
                r3.append(r7)
                com.bytedance.embed_device_register.e$c r7 = r1.a()
                java.lang.String r7 = r7.b()
                r3.append(r7)
                java.lang.String r3 = r3.toString()
                com.bytedance.embed_device_register.c.a(r6, r3)
                com.bytedance.embed_device_register.h r3 = r8.f1240b
                r3.f1276a = r1
                r8.a(r3)
            L_0x0094:
                com.bytedance.embed_device_register.e r1 = com.bytedance.embed_device_register.e.this
                android.content.Context r3 = r8.f1241c
                com.bytedance.embed_device_register.e$c$a r1 = com.bytedance.embed_device_register.e.a(r1, r3)
                com.bytedance.embed_device_register.e$c$a r0 = r1.b(r0)
                r0.a(r2)
                android.content.SharedPreferences r0 = r8.f1239a
                android.content.SharedPreferences$Editor r0 = r0.edit()
                int r2 = r2 + 1
                android.content.SharedPreferences$Editor r0 = r0.putInt(r4, r2)
                r0.apply()
                java.lang.String r0 = com.bytedance.embed_device_register.e.c.a.a(r1)
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L_0x0112
                long r2 = java.lang.System.currentTimeMillis()
                r1.b(r2)
                com.bytedance.embed_device_register.e r0 = com.bytedance.embed_device_register.e.this
                android.content.Context r2 = r8.f1242d
                long r2 = com.bytedance.embed_device_register.e.b(r0, r2)
                r1.c(r2)
                android.content.SharedPreferences r0 = r8.f1239a
                android.content.SharedPreferences$Editor r0 = r0.edit()
                com.bytedance.embed_device_register.e$c r2 = r1.a()
                java.lang.String r2 = r2.b()
                android.content.SharedPreferences$Editor r0 = r0.putString(r5, r2)
                r0.apply()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = com.bytedance.embed_device_register.e.b()
                r0.append(r2)
                java.lang.String r2 = "濵밞壽ﾚ濉밞壢ﾛ澻"
                java.lang.String r2 = m541(r2)
                java.lang.String r2 = r2.intern()
                r0.append(r2)
                com.bytedance.embed_device_register.e$c r2 = r1.a()
                java.lang.String r2 = r2.b()
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                com.bytedance.embed_device_register.c.a(r6, r0)
                com.bytedance.embed_device_register.h r0 = r8.f1240b
                r0.f1276a = r1
            L_0x0112:
                com.bytedance.embed_device_register.h r0 = r8.f1240b
                r8.a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embed_device_register.e.a.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f1246a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f1247b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f1248c;

        b(c.a aVar, long j2, CountDownLatch countDownLatch) {
            this.f1246a = aVar;
            this.f1247b = j2;
            this.f1248c = countDownLatch;
        }

        /* renamed from: ًٍَََُُُِِْٟٜٕٟٖٜٟٖٕٚٙٛٝٙ٘ٝٔٓٙٔٝٙٗٔ٘ٝ٘ٛٙ  reason: not valid java name and contains not printable characters */
        private static int m545(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 382969560;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍٍََََُُُِِّّْٖٖٜٕٝٞٔٙٙٞٚٔٛٔٗٚ٘٘ٔٛٔٛ  reason: not valid java name and contains not printable characters */
        private static String m546(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11581));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24428));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40375));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String intern = m546("\u2d69弞鷖ﾜⵖ弉鷅ﾻⵏ").intern();
            com.bytedance.embed_device_register.c.a(intern, e.f1235c + m546("ⵒ异鷤ﾚⵏ弚鷞ﾜⵘ弯鷘ﾑⵓ弉鷔ﾋⵘ弈鶍\uffdf").intern());
            bt a2 = bt.a.a(iBinder);
            try {
                try {
                    String a3 = a2.a();
                    boolean b2 = a2.b();
                    this.f1246a.a(a3).a(b2).b(System.currentTimeMillis()).a(SystemClock.elapsedRealtime() - this.f1247b);
                    com.bytedance.embed_device_register.c.a(intern, e.f1235c + m546("ⵒ弍鷞ﾛⴀ").intern() + a3 + m546("ⴝ弅鷄ﾫⵏ弍鷔ﾔ\u2d71弅鷚ﾖⵉ弉鷓ￂ").intern() + b2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                    this.f1246a.c(Log.getStackTraceString(e2));
                }
            } finally {
                this.f1248c.countDown();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.bytedance.embed_device_register.c.a(m546("\u2d69弞鷖ﾜⵖ弉鷅ﾻⵏ").intern(), e.f1235c + m546("ⵒ异鷤ﾚⵏ弚鷞ﾜⵘ弨鷞ﾌⵞ弃鷙ﾑⵘ式鷃ﾚⵙ彖鶗").intern());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        final String f1250a;

        /* renamed from: b  reason: collision with root package name */
        final String f1251b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f1252c;

        /* renamed from: d  reason: collision with root package name */
        final long f1253d;

        /* renamed from: e  reason: collision with root package name */
        final long f1254e;

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f1255f;

        /* renamed from: g  reason: collision with root package name */
        private final int f1256g;

        /* renamed from: h  reason: collision with root package name */
        private final long f1257h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f1258a;

            /* renamed from: b  reason: collision with root package name */
            private String f1259b;

            /* renamed from: c  reason: collision with root package name */
            private boolean f1260c;

            /* renamed from: d  reason: collision with root package name */
            private long f1261d;

            /* renamed from: e  reason: collision with root package name */
            private long f1262e;

            /* renamed from: f  reason: collision with root package name */
            private List<String> f1263f;

            /* renamed from: g  reason: collision with root package name */
            private int f1264g;

            /* renamed from: h  reason: collision with root package name */
            private long f1265h;

            a() {
                this.f1263f = new CopyOnWriteArrayList();
            }

            @NonNull
            static a d(String str) {
                a aVar = new a();
                if (TextUtils.isEmpty(str)) {
                    return aVar;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString(m550("褸맀").intern());
                    String optString2 = jSONObject.optString(m550("褸맗\uf3b8ﾋ褣맅\uf384ﾔ褎마\uf38eﾒ褸말\uf382ﾛ").intern());
                    String optString3 = jSONObject.optString(m550("褥맅\uf38cﾚ褎막\uf394").intern());
                    String optString4 = jSONObject.optString(m550("褥맍\uf38aﾚ").intern());
                    return new a().a(optString).a(Boolean.valueOf(optString2).booleanValue()).a(d.a(optString3, -1L)).b(d.a(optString4, -1L)).b(jSONObject.optString(m550("褣링\uf396ﾠ褸맀").intern())).a(d.a(jSONObject.optString(m550("褠맑\uf382ﾍ褨맻\uf393ﾖ褼링\uf394").intern()), -1)).c(d.a(jSONObject.optString(m550("褹맓\uf3b8ﾖ褵맻\uf391ﾚ褣맗\uf38eﾐ褿맻\uf384ﾐ褵링").intern()), -1L));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return aVar;
                }
            }

            /* renamed from: ًٌٌٌٍٍٍَََََِِِّّْٖٕٕٕٜٖٕٜٟٕٚٞٔٛٚٙٙٔ٘٘ٚٓ  reason: not valid java name and contains not printable characters */
            private static int m549(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 888154906;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌَََُُُِِّّْْْٕٜٜٕٜ٘ٓٗٔٚٗٚٓٚٗٚٚٔٚٓٓٚٚ  reason: not valid java name and contains not printable characters */
            private static String m550(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 35153));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47524));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 62439));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            a b(String str) {
                this.f1259b = str;
                return this;
            }

            a c(String str) {
                this.f1263f.add(str);
                return this;
            }

            a a(String str) {
                this.f1258a = str;
                return this;
            }

            a b(long j2) {
                this.f1262e = j2;
                return this;
            }

            a c(long j2) {
                this.f1265h = j2;
                return this;
            }

            a(a aVar) {
                this.f1263f = new CopyOnWriteArrayList();
                this.f1258a = aVar.f1258a;
                this.f1259b = aVar.f1259b;
                this.f1260c = aVar.f1260c;
                this.f1261d = aVar.f1261d;
                this.f1262e = aVar.f1262e;
                this.f1263f = new CopyOnWriteArrayList(aVar.f1263f);
                this.f1264g = aVar.f1264g;
                this.f1265h = aVar.f1265h;
            }

            a a(boolean z) {
                this.f1260c = z;
                return this;
            }

            boolean b() {
                return !TextUtils.isEmpty(this.f1258a);
            }

            a a(long j2) {
                this.f1261d = j2;
                return this;
            }

            a a(int i2) {
                this.f1264g = i2;
                return this;
            }

            c a() {
                return new c(this.f1258a, this.f1259b, this.f1260c, this.f1261d, this.f1262e, this.f1263f, this.f1264g, this.f1265h);
            }
        }

        c(String str, String str2, boolean z, long j2, long j3, List<String> list, int i2, long j4) {
            this.f1250a = str;
            this.f1251b = str2;
            this.f1252c = z;
            this.f1253d = j2;
            this.f1254e = j3;
            this.f1255f = Collections.unmodifiableList(new ArrayList(list));
            this.f1256g = i2;
            this.f1257h = j4;
        }

        /* renamed from: ًًًًٌٌٍََََُِّّّّْٜٕٖٕٕٕٝٚٝ٘٘ٙٚ٘ٝٚٓٗ٘ٔٗٚ  reason: not valid java name and contains not printable characters */
        private static String m547(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62517));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39176));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍَُُّّّّْْْٟٜٜٜٕٕٜ٘ٛٝٚٔٚٙٙٓٓ٘ٔٚٙ٘٘٘ٙٗ  reason: not valid java name and contains not printable characters */
        private static int m548(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 330269500;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Map<String, String> a() {
            HashMap hashMap = new HashMap();
            d.a(hashMap, m547("\uf45c푺").intern(), this.f1250a);
            d.a(hashMap, m547("\uf45c푭饗ﾋ\uf447푿饫ﾔ\uf46a푲饡ﾒ\uf45c푪饭ﾛ").intern(), String.valueOf(this.f1252c));
            d.a(hashMap, m547("\uf441푿饣ﾚ\uf46a푳饻").intern(), String.valueOf(this.f1253d));
            d.a(hashMap, m547("\uf447푻饹ﾠ\uf45c푺").intern(), this.f1251b);
            d.a(hashMap, m547("\uf45d푩饗ﾖ\uf451푁饾ﾚ\uf447푭饡ﾐ\uf45b푁饫ﾐ\uf451푻").intern(), String.valueOf(this.f1257h));
            return hashMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String b() {
            return new JSONObject(a()).toString();
        }
    }

    private e(Context context, SharedPreferences sharedPreferences) {
        if (context != null && a(StubApp.getOrigApplicationContext(context.getApplicationContext()))) {
            d.a(m539("∦ⳏ賃ﾜ∙Ⳙ賐ﾻ∀Ⲑ賓ﾊ∗ⳏ賛ￒ√Ⳑ賑").intern(), new a(sharedPreferences, new h(), StubApp.getOrigApplicationContext(context.getApplicationContext()), context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public c.a c(Context context) {
        c.a aVar = new c.a();
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Intent intent = new Intent(m539("∑Ⳓ賏\uffd1∇Ⳓ賆ﾖ∁ⲓ賍ﾏ∗ⳓ賆ﾚ∄Ⳕ賁ﾚ≜Ⳳ賲ﾺ∼\u2cf4賦ﾬ∭ⳮ賧ﾭ∤\u2cf4賡ﾺ").intern());
            intent.setPackage(m539("∑Ⳓ賏\uffd1√Ⳉ賃ﾈ∗Ⳕ貌ﾗ∅Ⳕ賆").intern());
            context.bindService(intent, new b(aVar, elapsedRealtime, countDownLatch), 1);
            countDownLatch.await();
        } catch (Throwable th) {
            th.printStackTrace();
            aVar.c(Log.getStackTraceString(th));
        }
        return new c.a(aVar);
    }

    /* renamed from: ًًٌَُُُّّّْْٕٕٜٕٕٟٓٝٚٝٝٞ٘ٙٙٙٛٗٛٛٝٝ٘ٝٙٝٙٚ  reason: not valid java name and contains not printable characters */
    private static String m539(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8818));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11453));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36002));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََُُُِّّْْْٕٕٜٖٖٟٖٜٖٓٙٞ٘ٓٞ٘٘ٞٓٝٛٞٝ٘  reason: not valid java name and contains not printable characters */
    private static int m540(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-440434931);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(Context context, SharedPreferences sharedPreferences) {
        com.bytedance.embed_device_register.c.a(m539("∦ⳏ賃ﾜ∙Ⳙ賐ﾻ∀").intern(), f1235c + m539("∛ⳓ賋ﾋ≈ⲝ").intern());
        b(context, sharedPreferences);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e b(Context context, SharedPreferences sharedPreferences) {
        if (f1236d == null) {
            synchronized (e.class) {
                if (f1236d == null) {
                    f1236d = new e(context, sharedPreferences);
                }
            }
        }
        return f1236d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g.c cVar) {
        this.f1238b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public c a() {
        return this.f1237a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        return d.a(context, m539("∑Ⳓ賏\uffd1√Ⳉ賃ﾈ∗Ⳕ貌ﾗ∅Ⳕ賆").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long b(Context context) {
        int i2 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m539("∑Ⳓ賏\uffd1√Ⳉ賃ﾈ∗Ⳕ貌ﾗ∅Ⳕ賆").intern(), 0);
            if (packageInfo != null) {
                i2 = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        return i2;
    }
}
