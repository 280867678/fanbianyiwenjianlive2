package com.huxq17.floatball.libarary.p264a;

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
import com.huxq17.floatball.libarary.p264a.p265a.C4686e;
import com.huxq17.floatball.libarary.p264a.p265a.HuaweiUtils;
import com.huxq17.floatball.libarary.p264a.p265a.MeizuUtils;
import com.huxq17.floatball.libarary.p264a.p265a.MiuiUtils;
import com.huxq17.floatball.libarary.p264a.p265a.QikuUtils;

/* renamed from: com.huxq17.floatball.libarary.a.a */
/* loaded from: classes2.dex */
public class FloatPermissionManager {

    /* renamed from: a */
    private static final String f26540a = "FloatPermissionManager";

    /* renamed from: b */
    private boolean f26541b = true;

    /* renamed from: c */
    private WindowManager f26542c = null;

    /* renamed from: d */
    private WindowManager.LayoutParams f26543d = null;

    /* renamed from: e */
    private Dialog f26544e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FloatPermissionManager.java */
    /* renamed from: com.huxq17.floatball.libarary.a.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4685a {
        /* renamed from: a */
        void mo14846a(boolean z);
    }

    /* renamed from: a */
    public void m14865a(Context context) {
        if (m14861b(context)) {
            m14849n(context);
        } else {
            m14860c(context);
        }
    }

    /* renamed from: b */
    public boolean m14861b(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            if (C4686e.m14824d()) {
                return m14858e(context);
            }
            if (C4686e.m14823e()) {
                return m14857f(context);
            }
            if (C4686e.m14825c()) {
                return m14859d(context);
            }
            if (C4686e.m14822f()) {
                return m14856g(context);
            }
        }
        return m14855h(context);
    }

    /* renamed from: d */
    private boolean m14859d(Context context) {
        return HuaweiUtils.m14848a(context);
    }

    /* renamed from: e */
    private boolean m14858e(Context context) {
        return MiuiUtils.m14840a(context);
    }

    /* renamed from: f */
    private boolean m14857f(Context context) {
        return MeizuUtils.m14844a(context);
    }

    /* renamed from: g */
    private boolean m14856g(Context context) {
        return QikuUtils.m14832a(context);
    }

    /* renamed from: h */
    private boolean m14855h(Context context) {
        Boolean bool;
        if (C4686e.m14823e()) {
            return m14857f(context);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                bool = (Boolean) Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, context);
            } catch (Exception e) {
                Log.e(f26540a, Log.getStackTraceString(e));
            }
            return bool.booleanValue();
        }
        bool = true;
        return bool.booleanValue();
    }

    /* renamed from: c */
    public void m14860c(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            if (C4686e.m14824d()) {
                m14851l(context);
            } else if (C4686e.m14823e()) {
                m14852k(context);
            } else if (C4686e.m14825c()) {
                m14853j(context);
            } else if (C4686e.m14822f()) {
                m14854i(context);
            }
        }
        m14850m(context);
    }

    /* renamed from: i */
    private void m14854i(final Context context) {
        m14863a(context, new AbstractC4685a() { // from class: com.huxq17.floatball.libarary.a.a.1
            @Override // com.huxq17.floatball.libarary.p264a.FloatPermissionManager.AbstractC4685a
            /* renamed from: a */
            public void mo14846a(boolean z) {
                if (z) {
                    QikuUtils.m14829b(context);
                } else {
                    Log.e(FloatPermissionManager.f26540a, "ROM:360, user manually refuse OVERLAY_PERMISSION");
                }
            }
        });
    }

    /* renamed from: j */
    private void m14853j(final Context context) {
        m14863a(context, new AbstractC4685a() { // from class: com.huxq17.floatball.libarary.a.a.2
            @Override // com.huxq17.floatball.libarary.p264a.FloatPermissionManager.AbstractC4685a
            /* renamed from: a */
            public void mo14846a(boolean z) {
                if (z) {
                    HuaweiUtils.m14845b(context);
                } else {
                    Log.e(FloatPermissionManager.f26540a, "ROM:huawei, user manually refuse OVERLAY_PERMISSION");
                }
            }
        });
    }

    /* renamed from: k */
    private void m14852k(final Context context) {
        m14863a(context, new AbstractC4685a() { // from class: com.huxq17.floatball.libarary.a.a.3
            @Override // com.huxq17.floatball.libarary.p264a.FloatPermissionManager.AbstractC4685a
            /* renamed from: a */
            public void mo14846a(boolean z) {
                if (z) {
                    MeizuUtils.m14842b(context);
                } else {
                    Log.e(FloatPermissionManager.f26540a, "ROM:meizu, user manually refuse OVERLAY_PERMISSION");
                }
            }
        });
    }

    /* renamed from: l */
    private void m14851l(final Context context) {
        m14863a(context, new AbstractC4685a() { // from class: com.huxq17.floatball.libarary.a.a.4
            @Override // com.huxq17.floatball.libarary.p264a.FloatPermissionManager.AbstractC4685a
            /* renamed from: a */
            public void mo14846a(boolean z) {
                if (z) {
                    MiuiUtils.m14837b(context);
                } else {
                    Log.e(FloatPermissionManager.f26540a, "ROM:miui, user manually refuse OVERLAY_PERMISSION");
                }
            }
        });
    }

    /* renamed from: m */
    private void m14850m(final Context context) {
        if (C4686e.m14823e()) {
            m14852k(context);
        } else if (Build.VERSION.SDK_INT >= 23) {
            m14863a(context, new AbstractC4685a() { // from class: com.huxq17.floatball.libarary.a.a.5
                @Override // com.huxq17.floatball.libarary.p264a.FloatPermissionManager.AbstractC4685a
                /* renamed from: a */
                public void mo14846a(boolean z) {
                    if (z) {
                        try {
                            Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get(null).toString());
                            intent.setFlags(268435456);
                            intent.setData(Uri.parse("package:" + context.getPackageName()));
                            context.startActivity(intent);
                        } catch (Exception e) {
                            Log.e(FloatPermissionManager.f26540a, Log.getStackTraceString(e));
                        }
                    } else {
                        Log.d(FloatPermissionManager.f26540a, "user manually refuse OVERLAY_PERMISSION");
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m14863a(Context context, AbstractC4685a aVar) {
        m14862a(context, "您的手机没有授予悬浮窗权限，请开启后再试", aVar);
    }

    /* renamed from: a */
    private void m14862a(Context context, String str, final AbstractC4685a aVar) {
        Dialog dialog = this.f26544e;
        if (dialog != null && dialog.isShowing()) {
            this.f26544e.dismiss();
        }
        this.f26544e = new AlertDialog.Builder(context).setCancelable(true).setTitle("").setMessage(str).setPositiveButton("现在去开启", new DialogInterface.OnClickListener() { // from class: com.huxq17.floatball.libarary.a.a.7
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                aVar.mo14846a(true);
                dialogInterface.dismiss();
            }
        }).setNegativeButton("暂不开启", new DialogInterface.OnClickListener() { // from class: com.huxq17.floatball.libarary.a.a.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                aVar.mo14846a(false);
                dialogInterface.dismiss();
            }
        }).create();
        this.f26544e.show();
    }

    /* renamed from: n */
    private void m14849n(Context context) {
        if (!this.f26541b) {
            Log.e(f26540a, "view is already added here");
            return;
        }
        this.f26541b = false;
        if (this.f26542c == null) {
            this.f26542c = (WindowManager) context.getApplicationContext().getSystemService("window");
        }
        Point point = new Point();
        this.f26542c.getDefaultDisplay().getSize(point);
        int i = point.x;
        int i2 = point.y;
        this.f26543d = new WindowManager.LayoutParams();
        this.f26543d.packageName = context.getPackageName();
        WindowManager.LayoutParams layoutParams = this.f26543d;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.flags = 65832;
        layoutParams.type = 2010;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.x = i - m14864a(context, 100.0f);
        this.f26543d.y = i2 - m14864a(context, 171.0f);
    }

    /* renamed from: a */
    private int m14864a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
