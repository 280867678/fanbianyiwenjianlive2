package c.d.a.a.h;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowManager;

/* compiled from: FloatPermissionManager.java */
/* loaded from: classes2.dex */
public class a {
    private static final String e = "FloatPermissionManager";

    /* renamed from: a  reason: collision with root package name */
    private boolean f2752a = true;

    /* renamed from: b  reason: collision with root package name */
    private WindowManager f2753b = null;

    /* renamed from: c  reason: collision with root package name */
    private WindowManager.LayoutParams f2754c = null;

    /* renamed from: d  reason: collision with root package name */
    private Dialog f2755d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* renamed from: c.d.a.a.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0097a implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2756a;

        C0097a(Context context) {
            this.f2756a = context;
        }

        @Override // c.d.a.a.h.a.h
        public void a(boolean z) {
            if (z) {
                c.d.a.a.h.b.d.a(this.f2756a);
            } else {
                Log.e(a.e, "ROM:360, user manually refuse OVERLAY_PERMISSION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class b implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2758a;

        b(Context context) {
            this.f2758a = context;
        }

        @Override // c.d.a.a.h.a.h
        public void a(boolean z) {
            if (z) {
                c.d.a.a.h.b.a.a(this.f2758a);
            } else {
                Log.e(a.e, "ROM:huawei, user manually refuse OVERLAY_PERMISSION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class c implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2760a;

        c(Context context) {
            this.f2760a = context;
        }

        @Override // c.d.a.a.h.a.h
        public void a(boolean z) {
            if (z) {
                c.d.a.a.h.b.b.a(this.f2760a);
            } else {
                Log.e(a.e, "ROM:meizu, user manually refuse OVERLAY_PERMISSION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class d implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2762a;

        d(Context context) {
            this.f2762a = context;
        }

        @Override // c.d.a.a.h.a.h
        public void a(boolean z) {
            if (z) {
                c.d.a.a.h.b.c.a(this.f2762a);
            } else {
                Log.e(a.e, "ROM:miui, user manually refuse OVERLAY_PERMISSION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class e implements h {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f2764a;

        e(Context context) {
            this.f2764a = context;
        }

        @Override // c.d.a.a.h.a.h
        public void a(boolean z) {
            if (z) {
                try {
                    Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get(null).toString());
                    intent.setFlags(268435456);
                    intent.setData(Uri.parse("package:" + this.f2764a.getPackageName()));
                    this.f2764a.startActivity(intent);
                } catch (Exception e) {
                    Log.e(a.e, Log.getStackTraceString(e));
                }
            } else {
                Log.d(a.e, "user manually refuse OVERLAY_PERMISSION");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class f implements DialogInterface.OnClickListener {
        final /* synthetic */ h o0;

        f(h hVar) {
            this.o0 = hVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.o0.a(false);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public class g implements DialogInterface.OnClickListener {
        final /* synthetic */ h o0;

        g(h hVar) {
            this.o0 = hVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            this.o0.a(true);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FloatPermissionManager.java */
    /* loaded from: classes2.dex */
    public interface h {
        void a(boolean z);
    }

    private void d(Context context) {
        a(context, new C0097a(context));
    }

    private void e(Context context) {
        if (c.d.a.a.h.b.e.c()) {
            j(context);
        } else if (Build.VERSION.SDK_INT >= 23) {
            a(context, new e(context));
        }
    }

    private boolean f(Context context) {
        Boolean bool;
        if (c.d.a.a.h.b.e.c()) {
            return i(context);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                bool = (Boolean) Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, context);
            } catch (Exception e2) {
                Log.e(e, Log.getStackTraceString(e2));
            }
            return bool.booleanValue();
        }
        bool = true;
        return bool.booleanValue();
    }

    private boolean g(Context context) {
        return c.d.a.a.h.b.a.b(context);
    }

    private void h(Context context) {
        a(context, new b(context));
    }

    private boolean i(Context context) {
        return c.d.a.a.h.b.b.b(context);
    }

    private void j(Context context) {
        a(context, new c(context));
    }

    private boolean k(Context context) {
        return c.d.a.a.h.b.c.b(context);
    }

    private void l(Context context) {
        a(context, new d(context));
    }

    private boolean m(Context context) {
        return c.d.a.a.h.b.d.b(context);
    }

    private void n(Context context) {
        if (!this.f2752a) {
            Log.e(e, "view is already added here");
            return;
        }
        this.f2752a = false;
        if (this.f2753b == null) {
            this.f2753b = (WindowManager) context.getApplicationContext().getSystemService("window");
        }
        Point point = new Point();
        this.f2753b.getDefaultDisplay().getSize(point);
        int i = point.x;
        int i2 = point.y;
        this.f2754c = new WindowManager.LayoutParams();
        this.f2754c.packageName = context.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f2754c;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 65832;
        layoutParams.type = 2010;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.x = i - a(context, 100.0f);
        this.f2754c.y = i2 - a(context, 171.0f);
    }

    public void a(Context context) {
        if (c(context)) {
            n(context);
        } else {
            b(context);
        }
    }

    public void b(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            if (c.d.a.a.h.b.e.d()) {
                l(context);
            } else if (c.d.a.a.h.b.e.c()) {
                j(context);
            } else if (c.d.a.a.h.b.e.b()) {
                h(context);
            } else if (c.d.a.a.h.b.e.a()) {
                d(context);
            }
        }
        e(context);
    }

    public boolean c(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            if (c.d.a.a.h.b.e.d()) {
                return k(context);
            }
            if (c.d.a.a.h.b.e.c()) {
                return i(context);
            }
            if (c.d.a.a.h.b.e.b()) {
                return g(context);
            }
            if (c.d.a.a.h.b.e.a()) {
                return m(context);
            }
        }
        return f(context);
    }

    private void a(Context context, h hVar) {
        a(context, "您的手机没有授予悬浮窗权限，请开启后再试", hVar);
    }

    private void a(Context context, String str, h hVar) {
        Dialog dialog = this.f2755d;
        if (dialog != null && dialog.isShowing()) {
            this.f2755d.dismiss();
        }
        this.f2755d = new AlertDialog.Builder(context).setCancelable(true).setTitle("").setMessage(str).setPositiveButton("现在去开启", new g(hVar)).setNegativeButton("暂不开启", new f(hVar)).create();
        this.f2755d.show();
    }

    private int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
