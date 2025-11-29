package com.google.firebase.iid;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import androidx.p013b.SimpleArrayMap;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import com.google.android.gms.tasks.C3830n;
import com.google.firebase.iid.zzm;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.firebase.iid.x */
/* loaded from: classes.dex */
final class C4140x {

    /* renamed from: a */
    private static int f23227a;

    /* renamed from: b */
    private static PendingIntent f23228b;

    /* renamed from: d */
    private final Context f23230d;

    /* renamed from: e */
    private final C4133q f23231e;

    /* renamed from: g */
    private Messenger f23233g;

    /* renamed from: h */
    private zzm f23234h;
    @GuardedBy("responseCallbacks")

    /* renamed from: c */
    private final SimpleArrayMap<String, C3827l<Bundle>> f23229c = new SimpleArrayMap<>();

    /* renamed from: f */
    private Messenger f23232f = new Messenger(new HandlerC4139w(this, Looper.getMainLooper()));

    public C4140x(Context context, C4133q qVar) {
        this.f23230d = context;
        this.f23231e = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m13917a(Message message) {
        if (message == null || !(message.obj instanceof Intent)) {
            Log.w("FirebaseInstanceId", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(new zzm.C4143a());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof zzm) {
                this.f23234h = (zzm) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.f23233g = (Messenger) parcelableExtra;
            }
        }
        Intent intent2 = (Intent) message.obj;
        String action = intent2.getAction();
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
            String stringExtra = intent2.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = intent2.getStringExtra("unregistered");
            }
            if (stringExtra == null) {
                String stringExtra2 = intent2.getStringExtra(IjkMediaPlayer.AbstractC6581e.f34281n);
                if (stringExtra2 == null) {
                    String valueOf = String.valueOf(intent2.getExtras());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
                    sb.append("Unexpected response, no error or registration id ");
                    sb.append(valueOf);
                    Log.w("FirebaseInstanceId", sb.toString());
                    return;
                }
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String valueOf2 = String.valueOf(stringExtra2);
                    Log.d("FirebaseInstanceId", valueOf2.length() != 0 ? "Received InstanceID error ".concat(valueOf2) : new String("Received InstanceID error "));
                }
                if (stringExtra2.startsWith("|")) {
                    String[] split = stringExtra2.split("\\|");
                    if (split.length <= 2 || !"ID".equals(split[1])) {
                        String valueOf3 = String.valueOf(stringExtra2);
                        Log.w("FirebaseInstanceId", valueOf3.length() != 0 ? "Unexpected structured response ".concat(valueOf3) : new String("Unexpected structured response "));
                        return;
                    }
                    String str = split[2];
                    String str2 = split[3];
                    if (str2.startsWith(":")) {
                        str2 = str2.substring(1);
                    }
                    m13915a(str, intent2.putExtra(IjkMediaPlayer.AbstractC6581e.f34281n, str2).getExtras());
                    return;
                }
                synchronized (this.f23229c) {
                    for (int i = 0; i < this.f23229c.size(); i++) {
                        m13915a(this.f23229c.m37279b(i), intent2.getExtras());
                    }
                }
                return;
            }
            Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
            if (matcher.matches()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                Bundle extras = intent2.getExtras();
                extras.putString("registration_id", group2);
                m13915a(group, extras);
            } else if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf4 = String.valueOf(stringExtra);
                Log.d("FirebaseInstanceId", valueOf4.length() != 0 ? "Unexpected response string: ".concat(valueOf4) : new String("Unexpected response string: "));
            }
        } else if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String valueOf5 = String.valueOf(action);
            Log.d("FirebaseInstanceId", valueOf5.length() != 0 ? "Unexpected response action: ".concat(valueOf5) : new String("Unexpected response action: "));
        }
    }

    /* renamed from: a */
    private static synchronized void m13919a(Context context, Intent intent) {
        synchronized (C4140x.class) {
            if (f23228b == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f23228b = PendingIntent.getBroadcast(context, 0, intent2, 0);
            }
            intent.putExtra("app", f23228b);
        }
    }

    /* renamed from: a */
    private final void m13915a(String str, Bundle bundle) {
        synchronized (this.f23229c) {
            C3827l<Bundle> remove = this.f23229c.remove(str);
            if (remove == null) {
                String valueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", valueOf.length() != 0 ? "Missing callback for ".concat(valueOf) : new String("Missing callback for "));
                return;
            }
            remove.m15564a((C3827l<Bundle>) bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m13918a(Bundle bundle) throws IOException {
        if (this.f23231e.m13927d() < 12000000) {
            return m13914b(bundle);
        }
        try {
            return (Bundle) C3830n.m15560a((AbstractC3826k<Object>) C4123g.m13950a(this.f23230d).m13947b(1, bundle));
        } catch (InterruptedException | ExecutionException e) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("Error making request: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            if (!(e.getCause() instanceof zzam) || ((zzam) e.getCause()).getErrorCode() != 4) {
                return null;
            }
            return m13914b(bundle);
        }
    }

    /* renamed from: b */
    private final Bundle m13914b(Bundle bundle) throws IOException {
        Bundle c = m13913c(bundle);
        if (c == null || !c.containsKey("google.messenger")) {
            return c;
        }
        Bundle c2 = m13913c(bundle);
        if (c2 == null || !c2.containsKey("google.messenger")) {
            return c2;
        }
        return null;
    }

    /* renamed from: a */
    private static synchronized String m13920a() {
        String num;
        synchronized (C4140x.class) {
            int i = f23227a;
            f23227a = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a3, code lost:
        if (r8.f23234h != null) goto L_0x00a5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.tasks.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.concurrent.TimeUnit] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00d3 -> B:63:0x00de). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d9 -> B:63:0x00de). Please submit an issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.os.Bundle m13913c(android.os.Bundle r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.C4140x.m13913c(android.os.Bundle):android.os.Bundle");
    }
}
