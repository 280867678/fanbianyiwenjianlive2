package d.e.d;

import android.annotation.SuppressLint;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.duoduo.dj.App;
import com.shoujiduoduo.dj.R;

/* compiled from: UploadWnd.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class o0 extends com.duoduo.ui.widgets.a implements View.OnClickListener {
    private static final String l = "UploadWnd";

    /* renamed from: k  reason: collision with root package name */
    private FragmentActivity f8989k;

    /* compiled from: UploadWnd.java */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            o0.this.f();
        }
    }

    /* compiled from: UploadWnd.java */
    /* loaded from: classes.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private o0(FragmentActivity fragmentActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_upload, (ViewGroup) null), -1, -1);
        this.f8989k = fragmentActivity;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new a());
        setTouchInterceptor(new b());
        b(getContentView());
    }

    private void b(View view) {
        a(view);
        view.findViewById(R.id.wnd_upload_song).setOnClickListener(this);
        view.findViewById(R.id.wnd_upload_video).setOnClickListener(this);
    }

    private void e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
    }

    private void g() {
        c();
    }

    public void d() {
        showAtLocation(this.f8989k.getWindow().getDecorView(), 81, 0, 0);
        e();
        g();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.wnd_upload_song /* 2131297569 */:
                o.c(this.f8989k);
                dismiss();
                return;
            case R.id.wnd_upload_video /* 2131297570 */:
                o.C(this.f8989k);
                dismiss();
                return;
            default:
                return;
        }
    }

    public static o0 a(FragmentActivity fragmentActivity) {
        return new o0(fragmentActivity);
    }
}
