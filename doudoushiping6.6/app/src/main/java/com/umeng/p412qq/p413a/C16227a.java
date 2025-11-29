package com.umeng.p412qq.p413a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.utils.C16502a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.qq.a.a */
/* loaded from: classes5.dex */
public class C16227a extends C16233b {

    /* renamed from: g */
    private String f50508g;

    /* renamed from: h */
    private WeakReference<Activity> f50509h;

    /* renamed from: i */
    private AbstractC16235d f50510i;

    public C16227a(C16239h hVar) {
        super(hVar);
    }

    /* renamed from: a */
    public int m23532a(Activity activity, String str, AbstractC16235d dVar, boolean z) {
        this.f50508g = str;
        this.f50509h = new WeakReference<>(activity);
        this.f50510i = dVar;
        if (m23531a(activity, z)) {
            return 1;
        }
        this.f50510i = new C16228a(this.f50510i);
        return m23529a(z, this.f50510i);
    }

    /* renamed from: a */
    private int m23529a(boolean z, AbstractC16235d dVar) {
        CookieSyncManager.createInstance(C16502a.m22599a());
        return 2;
    }

    /* renamed from: a */
    private boolean m23531a(Activity activity, boolean z) {
        Intent a = m23520a("com.tencent.open.agent.AgentActivity");
        if (a == null) {
            return false;
        }
        Bundle a2 = m23525a();
        if (z) {
            a2.putString("isadd", "1");
        }
        a2.putString("scope", this.f50508g);
        a2.putString("client_id", this.f50529b.m23500b());
        if (f50527f) {
            a2.putString(C16398a.f51320o, "desktop_m_qq-" + f50525d + C16737c.f52603s + "android" + C16737c.f52603s + f50524c + C16737c.f52603s + f50526e);
        } else {
            a2.putString(C16398a.f51320o, "openmobile_android");
        }
        a2.putString("need_pay", "1");
        a2.putString("oauth_app_name", C16245m.m23472a(C16502a.m22599a()));
        a.putExtra("key_action", "action_login");
        a.putExtra("key_params", a2);
        if (!m23521a(a)) {
            return false;
        }
        this.f50510i = new C16228a(this.f50510i);
        C16242k.m23481a().m23478a(11101, this.f50510i);
        m23522a(activity, a, 11101);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.qq.a.a$a */
    /* loaded from: classes5.dex */
    public class C16228a implements AbstractC16235d {

        /* renamed from: a */
        AbstractC16235d f50511a;

        public C16228a(AbstractC16235d dVar) {
            this.f50511a = dVar;
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23417a(Object obj) {
            JSONObject jSONObject;
            String str;
            if (obj != null && (jSONObject = (JSONObject) obj) != null) {
                boolean z = false;
                try {
                    if (jSONObject.getInt("sendinstall") == 1) {
                        z = true;
                    }
                    str = jSONObject.getString("installwording");
                } catch (JSONException unused) {
                    str = "";
                }
                String decode = URLDecoder.decode(str);
                if (!z || TextUtils.isEmpty(decode)) {
                    AbstractC16235d dVar = this.f50511a;
                    if (dVar != null) {
                        dVar.mo23417a(obj);
                        return;
                    }
                    return;
                }
                m23526a(decode, this.f50511a, obj);
            }
        }

        /* renamed from: a */
        private void m23526a(String str, final AbstractC16235d dVar, final Object obj) {
            PackageInfo packageInfo;
            Activity activity = (Activity) C16227a.this.f50509h.get();
            if (activity != null) {
                Dialog dialog = new Dialog(activity);
                dialog.requestWindowFeature(1);
                PackageManager packageManager = activity.getPackageManager();
                Drawable drawable = null;
                try {
                    packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    drawable = packageInfo.applicationInfo.loadIcon(packageManager);
                }
                View.OnClickListener onClickListener = new AbstractView$OnClickListenerC16232a(dialog) { // from class: com.umeng.qq.a.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (this.f50522d != null && this.f50522d.isShowing()) {
                            this.f50522d.dismiss();
                        }
                        AbstractC16235d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo23417a(obj);
                        }
                    }
                };
                View.OnClickListener onClickListener2 = new AbstractView$OnClickListenerC16232a(dialog) { // from class: com.umeng.qq.a.a.a.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (this.f50522d != null && this.f50522d.isShowing()) {
                            this.f50522d.dismiss();
                        }
                        AbstractC16235d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo23417a(obj);
                        }
                    }
                };
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setAlpha(0);
                dialog.getWindow().setBackgroundDrawable(colorDrawable);
                dialog.setContentView(m23528a(activity, drawable, str, onClickListener, onClickListener2));
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.umeng.qq.a.a.a.3
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        AbstractC16235d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.mo23417a(obj);
                        }
                    }
                });
                if (activity != null && !activity.isFinishing()) {
                    dialog.show();
                }
            }
        }

        /* renamed from: a */
        private Drawable m23527a(String str, Context context) {
            InputStream open;
            Bitmap bitmap;
            Drawable drawable = null;
            try {
                open = context.getApplicationContext().getAssets().open(str);
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (open == null) {
                return null;
            }
            if (str.endsWith(".9.png")) {
                try {
                    bitmap = BitmapFactory.decodeStream(open);
                } catch (OutOfMemoryError e2) {
                    e2.printStackTrace();
                    bitmap = null;
                }
                if (bitmap == null) {
                    return null;
                }
                byte[] ninePatchChunk = bitmap.getNinePatchChunk();
                NinePatch.isNinePatchChunk(ninePatchChunk);
                drawable = new NinePatchDrawable(bitmap, ninePatchChunk, new Rect(), null);
            } else {
                drawable = Drawable.createFromStream(open, str);
                open.close();
            }
            return drawable;
        }

        /* renamed from: a */
        private View m23528a(Context context, Drawable drawable, String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.density;
            RelativeLayout relativeLayout = new RelativeLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setId(1);
            int i = (int) (60.0f * f);
            int i2 = (int) (18.0f * f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
            layoutParams.addRule(9);
            layoutParams.setMargins(0, i2, (int) (6.0f * f), i2);
            relativeLayout.addView(imageView, layoutParams);
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setGravity(3);
            textView.setIncludeFontPadding(false);
            textView.setPadding(0, 0, 0, 0);
            textView.setLines(2);
            textView.setId(5);
            textView.setMinWidth((int) (185.0f * f));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(1, 1);
            layoutParams2.addRule(6, 1);
            float f2 = 5.0f * f;
            layoutParams2.setMargins(0, 0, (int) f2, 0);
            relativeLayout.addView(textView, layoutParams2);
            View view = new View(context);
            view.setBackgroundColor(Color.rgb(214, 214, 214));
            view.setId(3);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, 2);
            layoutParams3.addRule(3, 1);
            layoutParams3.addRule(5, 1);
            layoutParams3.addRule(7, 5);
            int i3 = (int) (12.0f * f);
            layoutParams3.setMargins(0, 0, 0, i3);
            relativeLayout.addView(view, layoutParams3);
            LinearLayout linearLayout = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5, 1);
            layoutParams4.addRule(7, 5);
            layoutParams4.addRule(3, 3);
            Button button = new Button(context);
            button.setText("跳过");
            button.setBackgroundDrawable(m23527a("buttonNegt.png", context));
            button.setTextColor(Color.rgb(36, 97, (int) Opcodes.INT_TO_DOUBLE));
            button.setTextSize(20.0f);
            button.setOnClickListener(onClickListener2);
            button.setId(4);
            int i4 = (int) (45.0f * f);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, i4);
            int i5 = (int) (14.0f * f);
            layoutParams5.rightMargin = i5;
            int i6 = (int) (4.0f * f);
            layoutParams5.leftMargin = i6;
            layoutParams5.weight = 1.0f;
            linearLayout.addView(button, layoutParams5);
            Button button2 = new Button(context);
            button2.setText("确定");
            button2.setTextSize(20.0f);
            button2.setTextColor(Color.rgb(255, 255, 255));
            button2.setBackgroundDrawable(m23527a("buttonPost.png", context));
            button2.setOnClickListener(onClickListener);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, i4);
            layoutParams6.weight = 1.0f;
            layoutParams6.rightMargin = i6;
            linearLayout.addView(button2, layoutParams6);
            relativeLayout.addView(linearLayout, layoutParams4);
            ViewGroup.LayoutParams layoutParams7 = new FrameLayout.LayoutParams((int) (279.0f * f), (int) (f * 163.0f));
            relativeLayout.setPadding(i5, 0, i3, i3);
            relativeLayout.setLayoutParams(layoutParams7);
            relativeLayout.setBackgroundColor(Color.rgb(247, 251, 247));
            PaintDrawable paintDrawable = new PaintDrawable(Color.rgb(247, 251, 247));
            paintDrawable.setCornerRadius(f2);
            relativeLayout.setBackgroundDrawable(paintDrawable);
            return relativeLayout;
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23418a(C16244l lVar) {
            AbstractC16235d dVar = this.f50511a;
            if (dVar != null) {
                dVar.mo23418a(lVar);
            }
        }

        @Override // com.umeng.p412qq.p413a.AbstractC16235d
        /* renamed from: a */
        public void mo23419a() {
            AbstractC16235d dVar = this.f50511a;
            if (dVar != null) {
                dVar.mo23419a();
            }
        }

        /* renamed from: com.umeng.qq.a.a$a$a */
        /* loaded from: classes5.dex */
        private abstract class AbstractView$OnClickListenerC16232a implements View.OnClickListener {

            /* renamed from: d */
            Dialog f50522d;

            AbstractView$OnClickListenerC16232a(Dialog dialog) {
                this.f50522d = dialog;
            }
        }
    }
}
