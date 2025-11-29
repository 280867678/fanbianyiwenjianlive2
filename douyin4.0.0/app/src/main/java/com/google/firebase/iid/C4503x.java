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
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import com.google.android.gms.tasks.C4193n;
import com.google.firebase.iid.zzm;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.firebase.iid.x */
/* loaded from: classes2.dex */
final class C4503x {

    /* renamed from: a */
    private static int f25253a;

    /* renamed from: b */
    private static PendingIntent f25254b;

    /* renamed from: d */
    private final Context f25256d;

    /* renamed from: e */
    private final C4496q f25257e;

    /* renamed from: g */
    private Messenger f25259g;

    /* renamed from: h */
    private zzm f25260h;
    @GuardedBy("responseCallbacks")

    /* renamed from: c */
    private final SimpleArrayMap<String, C4190l<Bundle>> f25255c = new SimpleArrayMap<>();

    /* renamed from: f */
    private Messenger f25258f = new Messenger(new HandlerC4502w(this, Looper.getMainLooper()));

    public C4503x(Context context, C4496q qVar) {
        this.f25256d = context;
        this.f25257e = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m16502a(Message message) {
        if (message == null || !(message.obj instanceof Intent)) {
            Log.w("FirebaseInstanceId", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(new zzm.C4506a());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof zzm) {
                this.f25260h = (zzm) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.f25259g = (Messenger) parcelableExtra;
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
                String stringExtra2 = intent2.getStringExtra(IjkMediaPlayer.AbstractC7649e.f37799n);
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
                    m16500a(str, intent2.putExtra(IjkMediaPlayer.AbstractC7649e.f37799n, str2).getExtras());
                    return;
                }
                synchronized (this.f25255c) {
                    for (int i = 0; i < this.f25255c.size(); i++) {
                        m16500a(this.f25255c.m42201b(i), intent2.getExtras());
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
                m16500a(group, extras);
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
    private static synchronized void m16504a(Context context, Intent intent) {
        synchronized (C4503x.class) {
            if (f25254b == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f25254b = PendingIntent.getBroadcast(context, 0, intent2, 0);
            }
            intent.putExtra("app", f25254b);
        }
    }

    /* renamed from: a */
    private final void m16500a(String str, Bundle bundle) {
        synchronized (this.f25255c) {
            C4190l<Bundle> remove = this.f25255c.remove(str);
            if (remove == null) {
                String valueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", valueOf.length() != 0 ? "Missing callback for ".concat(valueOf) : new String("Missing callback for "));
                return;
            }
            remove.m18149a((C4190l<Bundle>) bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m16503a(Bundle bundle) throws IOException {
        if (this.f25257e.m16512d() < 12000000) {
            return m16499b(bundle);
        }
        try {
            return (Bundle) C4193n.m18145a((AbstractC4189k<Object>) C4486g.m16535a(this.f25256d).m16532b(1, bundle));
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
            return m16499b(bundle);
        }
    }

    /* renamed from: b */
    private final Bundle m16499b(Bundle bundle) throws IOException {
        Bundle c = m16498c(bundle);
        if (c == null || !c.containsKey("google.messenger")) {
            return c;
        }
        Bundle c2 = m16498c(bundle);
        if (c2 == null || !c2.containsKey("google.messenger")) {
            return c2;
        }
        return null;
    }

    /* renamed from: a */
    private static synchronized String m16505a() {
        String num;
        synchronized (C4503x.class) {
            int i = f25253a;
            f25253a = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a3, code lost:
        if (r8.f25260h != null) goto L_0x00a5;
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
    private final android.os.Bundle m16498c(android.os.Bundle r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.C4503x.m16498c(android.os.Bundle):android.os.Bundle");
    }
}
