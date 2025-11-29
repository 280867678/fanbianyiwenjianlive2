package cn.jpush.android.helper;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* renamed from: cn.jpush.android.helper.e */
/* loaded from: classes.dex */
public class C1377e {

    /* renamed from: a */
    private static int f6790a = -1;

    /* renamed from: b */
    private static int f6791b = -1;

    /* renamed from: c */
    private static float f6792c = -1.0f;

    /* renamed from: d */
    private static float f6793d = -1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.helper.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC1380a {
        /* renamed from: a */
        void mo18352a(View view);
    }

    /* renamed from: a */
    public static int m18366a() {
        return f6790a;
    }

    /* renamed from: a */
    public static void m18363a(Context context) {
        try {
            if (f6790a == -1 || f6791b == -1) {
                m18356c(context);
                if (f6790a == -1 || f6791b == -1) {
                    m18358b(context);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m18362a(View view, AbstractC1380a aVar) {
        if (!(view == null || aVar == null)) {
            aVar.mo18352a(view);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m18362a(viewGroup.getChildAt(i), aVar);
                }
            }
        }
    }

    /* renamed from: b */
    public static int m18361b() {
        return f6791b;
    }

    @TargetApi(11)
    /* renamed from: b */
    private static void m18358b(Context context) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle("title");
        builder.setContentText("content");
        try {
            ViewGroup viewGroup = (ViewGroup) (Build.VERSION.SDK_INT >= 24 ? builder.createContentView() : (Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification()).contentView).apply(context, new FrameLayout(context));
            Logger.m18398d("NotificationStyleHelper", "begain fetch colors by internal , root view is :" + viewGroup);
            m18362a(viewGroup, new AbstractC1380a() { // from class: cn.jpush.android.helper.e.1
                @Override // cn.jpush.android.helper.C1377e.AbstractC1380a
                /* renamed from: a */
                public void mo18352a(View view) {
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        if ("title".equals(textView.getText().toString()) && C1377e.f6790a == -1) {
                            int unused = C1377e.f6790a = textView.getCurrentTextColor();
                            float unused2 = C1377e.f6792c = textView.getTextSize();
                        }
                        if ("content".equals(textView.getText().toString()) && C1377e.f6791b == -1) {
                            int unused3 = C1377e.f6791b = textView.getCurrentTextColor();
                            float unused4 = C1377e.f6793d = textView.getTextSize();
                        }
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m18396e("NotificationStyleHelper", "getNotificationColorInternal error:" + th.getMessage());
        }
    }

    /* renamed from: c */
    public static float m18357c() {
        return f6792c;
    }

    @TargetApi(11)
    /* renamed from: c */
    private static void m18356c(Context context) {
        try {
            Notification.Builder builder = new Notification.Builder(context);
            builder.setContentTitle("title");
            builder.setContentText("content");
            if (Build.VERSION.SDK_INT >= 16) {
                builder.setSubText("subtext");
            }
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate((Build.VERSION.SDK_INT >= 24 ? builder.createContentView() : (Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification()).contentView).getLayoutId(), (ViewGroup) null);
            Logger.m18398d("NotificationStyleHelper", "begain fetch colors by compat, root view is :" + viewGroup);
            m18362a(viewGroup, new AbstractC1380a() { // from class: cn.jpush.android.helper.e.2
                @Override // cn.jpush.android.helper.C1377e.AbstractC1380a
                /* renamed from: a */
                public void mo18352a(View view) {
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        if ("title".equals(textView.getText().toString()) && C1377e.f6790a == -1) {
                            int unused = C1377e.f6790a = textView.getCurrentTextColor();
                            float unused2 = C1377e.f6792c = textView.getTextSize();
                            Logger.m18398d("NotificationStyleHelper", "title color is :" + C1377e.f6790a);
                        }
                        if ("content".equals(textView.getText().toString()) && C1377e.f6791b == -1) {
                            int unused3 = C1377e.f6791b = textView.getCurrentTextColor();
                            float unused4 = C1377e.f6793d = textView.getTextSize();
                            Logger.m18398d("NotificationStyleHelper", "content color is :" + C1377e.f6791b);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m18396e("NotificationStyleHelper", "getNotificationColorCompat error:" + th.getMessage());
        }
    }

    /* renamed from: d */
    public static float m18355d() {
        return f6793d;
    }
}
