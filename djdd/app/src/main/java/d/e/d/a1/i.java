package d.e.d.a1;

import a.b.a.h0;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.util.f;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: SetCailingWithPhoneDialog.java */
/* loaded from: classes.dex */
public class i extends d.e.d.a1.a {
    private r t0;
    private EditText u0;
    private EditText v0;
    private String w0;
    private TextView x0;
    private Handler y0 = new c(this, null);
    Timer z0;

    /* compiled from: SetCailingWithPhoneDialog.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.x0.setEnabled(false);
            i.this.G0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetCailingWithPhoneDialog.java */
    /* loaded from: classes.dex */
    public class b extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        int f8258a = 60;

        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f8258a--;
            Message obtainMessage = i.this.y0.obtainMessage();
            obtainMessage.arg1 = this.f8258a;
            i.this.y0.sendMessage(obtainMessage);
        }
    }

    /* compiled from: SetCailingWithPhoneDialog.java */
    /* loaded from: classes.dex */
    private static class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<i> f8260a;

        /* synthetic */ c(i iVar, a aVar) {
            this(iVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            i iVar = this.f8260a.get();
            if (iVar != null) {
                iVar.g(message.arg1);
            }
        }

        private c(i iVar) {
            this.f8260a = new WeakReference<>(iVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        this.z0 = new Timer();
        this.z0.schedule(new b(), 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i2) {
        TextView textView = this.x0;
        if (textView != null) {
            if (i2 > 0) {
                textView.setText(i2 + "s");
                return;
            }
            textView.setText("获取验证码");
            this.x0.setEnabled(true);
        }
    }

    @Override // d.e.d.a1.a
    protected int F0() {
        return R.layout.dialog_set_cailing_with_phone_num;
    }

    public void c0() {
        Timer timer = this.z0;
        if (timer != null) {
            timer.cancel();
        }
        i.super.c0();
    }

    @Override // d.e.d.a1.a, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        if (id == R.id.positiveButton) {
            String obj = this.u0.getText().toString();
            if (!k0.h(obj)) {
                n0.a("请输入正确的手机号");
                return;
            }
            String str = this.w0;
            if (str == null || !str.equals(this.v0.getText().toString())) {
                n0.a("请输入正确的验证码");
                return;
            }
            d.getInstance().toInitAndOrderRingView(b(), obj, this.t0);
            E0();
            o0.d("Cailing", "ClickBt_bindPhone");
        } else if (id == R.id.reget_sms_code) {
            String obj2 = this.u0.getText().toString();
            if (!k0.h(obj2)) {
                n0.a("请输入正确的手机号");
            } else if (!f.f(obj2)) {
                n0.a("该功能只支持移动用户");
            } else {
                this.w0 = d.e.d.u0.c.a(obj2, new a());
            }
        }
    }

    @Override // d.e.d.a1.a
    public void a(View view, @h0 Bundle bundle) {
        super.a(view, bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.t0 = (r) g2.getSerializable(d.e.d.a1.a.KEY_SONG);
        }
        this.s0 = (Button) view.findViewById(R.id.positiveButton);
        this.u0 = (EditText) view.findViewById(R.id.et_phone_no);
        this.v0 = (EditText) view.findViewById(R.id.et_random_key);
        this.x0 = (TextView) view.findViewById(R.id.reget_sms_code);
        this.s0.setOnClickListener(this);
        this.x0.setOnClickListener(this);
        ((TextView) view.findViewById(R.id.tv_song_name)).setText("确定将" + this.t0.f3688b + "设置为最新彩铃吗?");
    }
}
