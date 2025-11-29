package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import com.mixpanel.android.mpmetrics.AbstractC8398r;
import com.mixpanel.android.mpmetrics.MixpanelNotificationData;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.ImageStore;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16770w;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.mpmetrics.m */
/* loaded from: classes3.dex */
public class C8392m {

    /* renamed from: a */
    public static final String f27097a = "com.mixpanel.push_notification_tap";

    /* renamed from: b */
    public static final String f27098b = "com.mixpanel.push_notification_dismissed";

    /* renamed from: c */
    protected static final String f27099c = "button";

    /* renamed from: d */
    protected static final String f27100d = "notification";

    /* renamed from: g */
    private static final String f27101g = "VISIBILITY_PRIVATE";

    /* renamed from: h */
    private static final String f27102h = "VISIBILITY_PUBLIC";

    /* renamed from: i */
    private static final String f27103i = "VISIBILITY_SECRET";

    /* renamed from: j */
    private static final String f27104j = "yyyy-MM-dd'T'HH:mm:ss";

    /* renamed from: k */
    private static final String f27105k = "yyyy-MM-dd'T'HH:mm:ssz";

    /* renamed from: l */
    private static final String f27106l = "yyyy-MM-dd'T'HH:mm:ss'Z'";

    /* renamed from: e */
    protected final int f27107e;

    /* renamed from: f */
    private final String f27108f;

    /* renamed from: m */
    private Context f27109m;

    /* renamed from: n */
    private AbstractC8397q f27110n;

    /* renamed from: o */
    private Notification.Builder f27111o;

    /* renamed from: p */
    private long f27112p;

    /* renamed from: q */
    private MixpanelNotificationData f27113q;

    /* renamed from: r */
    private int f27114r;

    /* renamed from: s */
    private boolean f27115s;

    public C8392m(Context context) {
        this(context, new Notification.Builder(context), System.currentTimeMillis());
    }

    public C8392m(Context context, Notification.Builder builder, long j) {
        this.f27108f = "MixpanelAPI.MixpanelPushNotification";
        this.f27115s = false;
        this.f27109m = context;
        this.f27111o = builder;
        this.f27110n = m42594a(context);
        this.f27112p = j;
        int i = (int) j;
        this.f27107e = i;
        this.f27114r = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Notification m42593a(Intent intent) {
        Notification notification;
        m42584b(intent);
        MixpanelNotificationData mixpanelNotificationData = this.f27113q;
        if (mixpanelNotificationData == null) {
            return null;
        }
        if (mixpanelNotificationData.m42954s()) {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Notification will not be shown because 'mp_silent = true'");
            return null;
        } else if (this.f27113q.m42971g() == null) {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Notification will not be shown because 'mp_message' was null");
            return null;
        } else if (this.f27113q.m42971g().equals("")) {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Notification will not be shown because 'mp_message' was empty");
            return null;
        } else {
            m42596a();
            if (Build.VERSION.SDK_INT >= 16) {
                notification = this.f27111o.build();
            } else {
                notification = this.f27111o.getNotification();
            }
            if (!this.f27113q.m42957p()) {
                notification.flags = 16 | notification.flags;
            }
            return notification;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x00ef, code lost:
        if (r4 < 0) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m42584b(android.content.Intent r26) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8392m.m42584b(android.content.Intent):void");
    }

    /* renamed from: a */
    protected void m42596a() {
        this.f27111o.setContentTitle(this.f27113q.m42976e()).setContentText(this.f27113q.m42971g()).setTicker(this.f27113q.m42958o() == null ? this.f27113q.m42971g() : this.f27113q.m42958o()).setContentIntent(PendingIntent.getActivity(this.f27109m, this.f27107e, m42591a(this.f27113q.m42953t()), C16398a.f51297ad)).setDeleteIntent(PendingIntent.getBroadcast(this.f27109m, 0, m42571i(), 0));
        m42580c();
        m42578d();
        m42576e();
        m42574f();
        m42573g();
        m42570j();
        m42569k();
        m42568l();
        m42567m();
        m42585b();
    }

    /* renamed from: b */
    protected void m42585b() {
        if (Build.VERSION.SDK_INT >= 16 && this.f27113q.m42973f() != null) {
            this.f27111o.setSubText(this.f27113q.m42973f());
        }
    }

    /* renamed from: c */
    protected void m42580c() {
        if (Build.VERSION.SDK_INT < 21 || this.f27113q.m42982c() == -1) {
            this.f27111o.setSmallIcon(this.f27113q.m42995a());
        } else {
            this.f27111o.setSmallIcon(this.f27113q.m42982c());
        }
    }

    /* renamed from: d */
    protected void m42578d() {
        if (this.f27113q.m42987b() == null) {
            return;
        }
        if (this.f27110n.mo42504a(this.f27113q.m42987b())) {
            this.f27111o.setLargeIcon(m42595a(this.f27110n.mo42502b(this.f27113q.m42987b())));
        } else if (this.f27113q.m42987b().startsWith("http")) {
            Bitmap e = m42575e(this.f27113q.m42987b());
            if (e != null) {
                this.f27111o.setLargeIcon(e);
            }
        } else {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "large icon data was sent but did match a resource name or a valid url: " + this.f27113q.m42987b());
        }
    }

    /* renamed from: e */
    protected void m42576e() {
        if (Build.VERSION.SDK_INT < 16) {
            return;
        }
        if (this.f27113q.m42979d() == null || !this.f27113q.m42979d().startsWith("http")) {
            m42587a(this.f27113q.m42971g());
            return;
        }
        try {
            Bitmap e = m42575e(this.f27113q.m42979d());
            if (e == null) {
                m42587a(this.f27113q.m42971g());
            } else {
                m42592a(e);
            }
        } catch (Exception unused) {
            m42587a(this.f27113q.m42971g());
        }
    }

    /* renamed from: a */
    protected void m42587a(String str) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f27111o.setStyle(new Notification.BigTextStyle().bigText(str));
        }
    }

    /* renamed from: a */
    protected void m42592a(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f27111o.setStyle(new Notification.BigPictureStyle().bigPicture(bitmap));
        }
    }

    /* renamed from: f */
    protected void m42574f() {
        if (Build.VERSION.SDK_INT >= 21 && this.f27113q.m42967i() != -1) {
            this.f27111o.setColor(this.f27113q.m42967i());
        }
    }

    /* renamed from: g */
    protected void m42573g() {
        if (Build.VERSION.SDK_INT >= 20) {
            int i = 0;
            while (i < this.f27113q.m42965j().size()) {
                MixpanelNotificationData.C8332a aVar = this.f27113q.m42965j().get(i);
                i++;
                this.f27111o.addAction(m42588a(aVar.m42949a(), aVar.m42946b(), aVar.m42944c(), i));
            }
        }
    }

    /* renamed from: b */
    protected List<MixpanelNotificationData.C8332a> m42581b(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("lbl");
                    MixpanelNotificationData.C8333b c = m42579c(jSONObject.getString("ontap"));
                    String string2 = jSONObject.getString("id");
                    if (!(c == null || string == null || string2 == null)) {
                        arrayList.add(new MixpanelNotificationData.C8332a(string, c, string2));
                    }
                    C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Null button data received. No buttons will be rendered.");
                }
            } catch (JSONException e) {
                C8435f.m42384e("MixpanelAPI.MixpanelPushNotification", "Exception parsing buttons payload", e);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    protected MixpanelNotificationData.C8333b m42579c(String str) {
        MixpanelNotificationData.C8333b bVar;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            if (!string.equals(MixpanelNotificationData.PushTapActionType.HOMESCREEN.toString())) {
                bVar = new MixpanelNotificationData.C8333b(MixpanelNotificationData.PushTapActionType.fromString(string), jSONObject.getString("uri"));
            } else {
                bVar = new MixpanelNotificationData.C8333b(MixpanelNotificationData.PushTapActionType.fromString(string));
            }
            if (!bVar.m42943a().toString().equals(MixpanelNotificationData.PushTapActionType.ERROR.toString())) {
                return bVar;
            }
            this.f27115s = true;
            return new MixpanelNotificationData.C8333b(MixpanelNotificationData.PushTapActionType.HOMESCREEN);
        } catch (JSONException unused) {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Exception occurred while parsing ontap");
            return null;
        }
    }

    /* renamed from: d */
    protected MixpanelNotificationData.C8333b m42577d(String str) {
        if (str != null) {
            return new MixpanelNotificationData.C8333b(MixpanelNotificationData.PushTapActionType.URL_IN_BROWSER, str);
        }
        return null;
    }

    /* renamed from: h */
    protected MixpanelNotificationData.C8333b m42572h() {
        return new MixpanelNotificationData.C8333b(MixpanelNotificationData.PushTapActionType.HOMESCREEN);
    }

    @TargetApi(20)
    /* renamed from: a */
    protected Notification.Action m42588a(CharSequence charSequence, MixpanelNotificationData.C8333b bVar, String str, int i) {
        return new Notification.Action.Builder(0, charSequence, m42589a(bVar, str, charSequence, i)).build();
    }

    /* renamed from: a */
    protected PendingIntent m42589a(MixpanelNotificationData.C8333b bVar, String str, CharSequence charSequence, int i) {
        return PendingIntent.getActivity(this.f27109m, this.f27107e + i, m42590a(bVar, str, charSequence), C16398a.f51297ad);
    }

    /* renamed from: a */
    protected Intent m42590a(MixpanelNotificationData.C8333b bVar, String str, CharSequence charSequence) {
        return new Intent().setClass(this.f27109m, MixpanelNotificationRouteActivity.class).putExtras(m42582b(bVar, str, charSequence)).setFlags(1073741824);
    }

    /* renamed from: a */
    protected Intent m42591a(MixpanelNotificationData.C8333b bVar) {
        return new Intent().setAction(f27097a).setClass(this.f27109m, MixpanelNotificationRouteActivity.class).putExtras(m42583b(bVar)).setFlags(1073741824);
    }

    /* renamed from: i */
    protected Intent m42571i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("mp_message_id", this.f27113q.m42951v());
        bundle.putCharSequence("mp_campaign_id", this.f27113q.m42952u());
        bundle.putCharSequence("mp_canonical_notification_id", m42562r());
        bundle.putCharSequence(MixpanelNotificationData.f26798b, this.f27113q.m42950w());
        return new Intent().setAction(f27098b).setClass(this.f27109m, MixpanelPushNotificationDismissedReceiver.class).putExtras(bundle);
    }

    /* renamed from: b */
    protected Bundle m42583b(MixpanelNotificationData.C8333b bVar) {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("mp_tap_target", "notification");
        bundle.putCharSequence("mp_tap_action_type", bVar.m42943a().toString());
        bundle.putCharSequence("mp_tap_action_uri", bVar.m42942b());
        bundle.putCharSequence("mp_message_id", this.f27113q.m42951v());
        bundle.putCharSequence("mp_campaign_id", this.f27113q.m42952u());
        bundle.putInt("mp_notification_id", this.f27114r);
        bundle.putBoolean("mp_is_sticky", this.f27113q.m42957p());
        bundle.putCharSequence("mp_tag", this.f27113q.m42960m());
        bundle.putCharSequence("mp_canonical_notification_id", m42562r());
        bundle.putCharSequence(MixpanelNotificationData.f26798b, this.f27113q.m42950w());
        return bundle;
    }

    /* renamed from: b */
    protected Bundle m42582b(MixpanelNotificationData.C8333b bVar, String str, CharSequence charSequence) {
        Bundle b = m42583b(bVar);
        b.putCharSequence("mp_tap_target", f27099c);
        b.putCharSequence("mp_button_id", str);
        b.putCharSequence("mp_button_label", charSequence);
        return b;
    }

    /* renamed from: j */
    protected void m42570j() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) this.f27109m.getSystemService("notification");
            String B = this.f27113q.m42961l() == null ? C8368i.m42788a(this.f27109m).m42797B() : this.f27113q.m42961l();
            notificationManager.createNotificationChannel(new NotificationChannel(B, C8368i.m42788a(this.f27109m).m42796C(), 3));
            this.f27111o.setChannelId(B);
            return;
        }
        this.f27111o.setDefaults(C8368i.m42788a(this.f27109m).m42758x());
    }

    /* renamed from: k */
    protected void m42569k() {
        if (this.f27113q.m42963k() > 0) {
            this.f27111o.setNumber(this.f27113q.m42963k());
        }
    }

    /* renamed from: l */
    protected void m42568l() {
        if (Build.VERSION.SDK_INT >= 17) {
            this.f27111o.setShowWhen(true);
        }
        if (this.f27113q.m42956q() == null) {
            this.f27111o.setWhen(this.f27112p);
            return;
        }
        Date a = m42586a("yyyy-MM-dd'T'HH:mm:ssz", this.f27113q.m42956q());
        if (a == null) {
            a = m42586a("yyyy-MM-dd'T'HH:mm:ss'Z'", this.f27113q.m42956q());
        }
        if (a == null) {
            a = m42586a(f27104j, this.f27113q.m42956q());
        }
        if (a == null) {
            C8435f.m42391b("MixpanelAPI.MixpanelPushNotification", "Unable to parse date string into datetime: " + this.f27113q.m42956q());
            return;
        }
        this.f27111o.setWhen(a.getTime());
    }

    /* renamed from: m */
    protected void m42567m() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f27111o.setVisibility(this.f27113q.m42955r());
        }
    }

    /* renamed from: n */
    protected ApplicationInfo m42566n() {
        try {
            return this.f27109m.getPackageManager().getApplicationInfo(this.f27109m.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: o */
    protected CharSequence m42565o() {
        ApplicationInfo n = m42566n();
        return n != null ? this.f27109m.getPackageManager().getApplicationLabel(n) : "A message for you";
    }

    /* renamed from: p */
    protected int m42564p() {
        ApplicationInfo n = m42566n();
        if (n != null) {
            return n.icon;
        }
        return 17301651;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public int m42563q() {
        return this.f27114r;
    }

    /* renamed from: r */
    protected String m42562r() {
        if (this.f27113q.m42960m() != null) {
            return this.f27113q.m42960m();
        }
        return Integer.toString(this.f27114r);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public boolean m42561s() {
        return this.f27113q != null && !this.f27115s;
    }

    /* renamed from: t */
    protected void m42560t() {
        String u = this.f27113q.m42952u();
        String v = this.f27113q.m42951v();
        String w = this.f27113q.m42950w();
        if (u != null && v != null) {
            C8369j.m42750a(this.f27109m, Integer.valueOf(u), Integer.valueOf(v), m42562r(), w, "$push_notification_received", new JSONObject());
            C8369j a = C8369j.m42749a(this.f27109m, w);
            if (a != null && a.m42673n()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(C16770w.f52683a, "push");
                } catch (JSONException unused) {
                }
                C8369j.m42750a(this.f27109m, Integer.valueOf(u), Integer.valueOf(v), m42562r(), w, "$campaign_received", jSONObject);
            }
        }
    }

    /* renamed from: a */
    private Date m42586a(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
            if (str.equals("yyyy-MM-dd'T'HH:mm:ss'Z'")) {
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            }
            return simpleDateFormat.parse(str2);
        } catch (ParseException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public MixpanelNotificationData m42559u() {
        return this.f27113q;
    }

    /* renamed from: a */
    Bitmap m42595a(int i) {
        return BitmapFactory.decodeResource(this.f27109m.getResources(), i);
    }

    /* renamed from: e */
    Bitmap m42575e(String str) {
        try {
            return new ImageStore(this.f27109m, "MixpanelPushNotification").m42420b(str);
        } catch (ImageStore.CantGetImageException unused) {
            return null;
        }
    }

    /* renamed from: a */
    AbstractC8397q m42594a(Context context) {
        String F = C8368i.m42788a(context).m42793F();
        if (F == null) {
            F = context.getPackageName();
        }
        return new AbstractC8398r.C8399a(F, context);
    }
}
