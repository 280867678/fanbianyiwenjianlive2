package cd;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̗̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22431 {
    public static final String TAG = "SplashCore";

    /* renamed from: ̖̙̖̖̗̗̗  reason: not valid java name and contains not printable characters */
    private static C22431 f68068;
    private WeakReference<LinearLayout> mView;
    private WindowManager mWindowManager;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68069 = false;

    /* renamed from: ̖̙̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private File f68070;

    /* renamed from: ̗̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    public static C22431 m72747() {
        if (f68068 == null) {
            f68068 = new C22431();
        }
        return f68068;
    }

    /* renamed from: ̗ */
    public void m69437(C22394 r7) {
        if (Build.VERSION.SDK_INT >= 16 && !this.f68069) {
            Activity activity = App.m73469();
            this.f68070 = new File(activity.getCacheDir(), CryptoBox.decrypt("68B05144A3322C6C"));
            if (!C22489.m72875().equals(r7.getUrl()) || !this.f68070.exists() || this.f68070.length() <= 0) {
                Log.d(CryptoBox.decrypt("F1ACDF9AE022A2791A6D9D33E394BE6C"), CryptoBox.decrypt("E9338BA1C770EF05E91BD9730ABD11D7778CAB0E39219BF8"));
                C22439.m69428(r7.getUrl(), this.f68070.getAbsolutePath(), 0, new C22437(this, activity, r7));
                return;
            }
            m69441(r7);
            Log.d(CryptoBox.decrypt("F1ACDF9AE022A2791A6D9D33E394BE6C"), CryptoBox.decrypt("AA6A6B46E1AEEC2917C80752C243A66CA8AE91726F6C1EFD"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̖ */
    public void m69441(C22394 r8) {
        Activity activity = App.m73469();
        this.mWindowManager = (WindowManager) activity.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        Drawable drawable = m69439(this.f68070);
        this.mView = new WeakReference<>(new LinearLayout(activity));
        this.mView.get().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        imageView.setImageDrawable(drawable);
        if (this.mView.get() != null) {
            this.mView.get().addView(imageView);
        }
        imageView.setOnClickListener(new View$OnClickListenerC22436(this, r8.m72711(), r8.m72712(), activity));
        layoutParams.flags = 132096;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        LinearLayout linearLayout = this.mView.get();
        if (linearLayout != null) {
            if (m69438(activity)) {
                this.mWindowManager.addView(linearLayout, layoutParams);
            } else {
                m72746();
                return;
            }
        }
        m72748(r8.getSecond());
        C22489.m72870(r8.getUrl());
    }

    /* renamed from: ̗̙̙̙̗  reason: not valid java name and contains not printable characters */
    private void m72748(int i) {
        new Handler().postDelayed(new Runnable() { // from class: cd.-$$Lambda$̖̗̖̖̖̖$yi0aRj-w8_OqrDHwxjdhUKC8UPw
            @Override // java.lang.Runnable
            public final void run() {
                C22431.this.m72746();
            }
        }, i * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ̗̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public void m72746() {
        WeakReference<LinearLayout> weakReference;
        LinearLayout linearLayout;
        try {
            if (!(this.mView == null || (linearLayout = this.mView.get()) == null || this.mWindowManager == null)) {
                this.mWindowManager.removeView(linearLayout);
            }
            this.mWindowManager = null;
            this.f68069 = true;
            weakReference = this.mView;
            if (weakReference == null) {
                return;
            }
        } catch (Throwable unused) {
            this.f68069 = true;
            weakReference = this.mView;
            if (weakReference == null) {
                return;
            }
        }
        weakReference.clear();
    }

    /* renamed from: ̖ */
    private Drawable m69439(File file) {
        try {
            return Drawable.createFromStream(new FileInputStream(file), CryptoBox.decrypt("3577B6E635644962CAD4AD27EFB65A2D"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: ̖̙ */
    private static boolean m69438(Activity activity) {
        if (activity != null) {
            return !activity.isFinishing();
        }
        return false;
    }
}
