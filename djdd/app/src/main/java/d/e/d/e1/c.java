package d.e.d.e1;

import a.b.a.h0;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.ui.widgets.d;
import com.duoduo.util.f;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;

/* compiled from: CreateSongMenuDialog.java */
/* loaded from: classes.dex */
public class c extends com.duoduo.ui.widgets.d {
    private EditText G0;
    private CheckBox H0;
    private TextView I0;
    private ImageView J0;

    /* compiled from: CreateSongMenuDialog.java */
    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            int length = charSequence.length();
            TextView textView = c.this.I0;
            textView.setText(length + "/20");
            if (length > 0) {
                c.this.J0.setVisibility(0);
            } else {
                c.this.J0.setVisibility(8);
            }
        }
    }

    /* compiled from: CreateSongMenuDialog.java */
    /* loaded from: classes.dex */
    class b implements d.e {
        b() {
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            String trim = c.this.G0.getText().toString().trim();
            if (!k0.e(trim)) {
                d.e.d.u0.c.a(trim, c.this.H0.isChecked() ? 1 : 0);
                o0.d(o0.EVENT_SONG_LIST, "Create");
                return;
            }
            n0.a("歌单标题不能为空");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* compiled from: CreateSongMenuDialog.java */
    /* renamed from: d.e.d.e1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0224c implements View.OnClickListener {
        View$OnClickListenerC0224c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.G0.setText("");
        }
    }

    /* compiled from: CreateSongMenuDialog.java */
    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.a(c.this.b());
        }
    }

    public c() {
        this.z0 = "新建歌单";
    }

    public void f0() {
        c.super.f0();
        this.G0.postDelayed(new d(), 200L);
    }

    @Override // com.duoduo.ui.widgets.d
    public void a(View view, @h0 Bundle bundle) {
        super.a(view, bundle);
        this.G0.requestFocus();
        this.G0.addTextChangedListener(new a());
        this.x0 = new b();
        this.J0.setOnClickListener(new View$OnClickListenerC0224c());
    }

    @Override // com.duoduo.ui.widgets.d
    protected View a(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(i()).inflate(R.layout.layout_create_song_menu, viewGroup, false);
        this.G0 = (EditText) inflate.findViewById(R.id.et_title);
        this.H0 = (CheckBox) inflate.findViewById(R.id.cb_private);
        this.I0 = (TextView) inflate.findViewById(R.id.tv_title_cnt);
        this.J0 = (ImageView) inflate.findViewById(R.id.iv_cancel);
        return inflate;
    }
}
