package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import e.c.a.k.c0;
import e.c.a.k.v;
import me.pzyhe.gdlrup.R;

/* compiled from: NoticeMsgDialog.java */
/* loaded from: classes.dex */
public class i0 extends e.f.a.a.a {

    /* renamed from: b  reason: collision with root package name */
    public String f8365b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8366c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8367d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8368e;

    /* renamed from: f  reason: collision with root package name */
    public a f8369f;

    /* compiled from: NoticeMsgDialog.java */
    /* loaded from: classes.dex */
    public interface a {
        void a();

        void c();
    }

    public i0(@NonNull Context context, String str) {
        this(context, (int) R.style.CustomDialogWithBg);
        this.f8365b = str;
    }

    public void a(a aVar) {
        this.f8369f = aVar;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        v.a("BL_DIALOG_NOTICE_MSG");
        if (window != null) {
            this.f8366c = (TextView) window.findViewById(R.id.tv_content);
            this.f8367d = (TextView) window.findViewById(R.id.btn_app_center);
            this.f8368e = (TextView) window.findViewById(R.id.btn_confirm);
            if (!TextUtils.isEmpty(this.f8365b)) {
                this.f8366c.setText(c0.a(this.f8365b.replaceAll("#", IOUtils.LINE_SEPARATOR_UNIX), -206539));
            }
            this.f8366c.setAutoLinkMask(1);
            this.f8366c.setMovementMethod(ScrollingMovementMethod.getInstance());
            this.f8368e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i0.this.a(view);
                }
            });
            this.f8367d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i0.this.b(view);
                }
            });
        }
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_notice_msg;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
        v.a("BL_DIALOG_NOTICE_MSG_CONFIRM");
        a aVar = this.f8369f;
        if (aVar != null) {
            aVar.c();
        }
    }

    public i0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        v.a("BL_DIALOG_NOTICE_MSG_APP_CENTER");
        a aVar = this.f8369f;
        if (aVar != null) {
            aVar.a();
        }
    }
}
