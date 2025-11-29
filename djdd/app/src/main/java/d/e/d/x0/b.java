package d.e.d.x0;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.ali.auth.third.login.LoginConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.duoduo.data.model.l;
import com.duoduo.dj.App;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.p;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.e;
import d.e.d.o;
import java.util.List;

/* compiled from: EditLyricFragment.java */
/* loaded from: classes.dex */
public class b extends e implements View.OnClickListener {
    private static final String E0 = "EditLyricFragment";
    private EditText B0;
    private TextView C0;
    private ImageView D0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditLyricFragment.java */
    /* loaded from: classes.dex */
    public class a extends TypeReference<c> {
        a() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public b() {
        this.f0 = App.d().getString(R.string.lyric_edit_lyr);
    }

    private void E0() {
        String b2 = c.b(d.e.b.a.Project.f9228a);
        if (p.p(b2)) {
            try {
                c cVar = (c) JSON.parseObject(p.r(b2), new a(), new Feature[0]);
                if (cVar != null && cVar.f9228a > 0) {
                    d.e.b.a.Project = cVar;
                }
            } catch (Exception e2) {
                n0.a(k0.b((int) R.string.lyric_read_err) + e2.getMessage());
                e2.printStackTrace();
            }
        }
        List<l> list = d.e.b.a.Project.f9232e;
        if (list != null && list.size() > 0) {
            this.B0.setText(d.e.b.a.Project.c());
        } else if (!k0.e(d.e.b.a.Project.f9231d)) {
            this.B0.setText(d.e.b.a.Project.f9231d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        this.B0 = (EditText) view.findViewById(R.id.et_lyric_content);
        this.C0 = (TextView) view.findViewById(R.id.lyric_song_name);
        this.D0 = (ImageView) view.findViewById(R.id.lyric_song_cover);
        TextView textView = this.C0;
        textView.setText(d.e.b.a.Project.f9229b + LoginConstants.UNDER_LINE + d.e.b.a.Project.f9228a);
        view.findViewById(R.id.btn_lyric_remove_empty).setOnClickListener(this);
        view.findViewById(R.id.btn_lyric_next).setOnClickListener(this);
    }

    public void f0() {
        b.super.f0();
        E0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_lyric_next /* 2131296427 */:
                String trim = this.B0.getText().toString().trim();
                c cVar = d.e.b.a.Project;
                cVar.f9231d = trim;
                if (cVar.f9231d.length() > 100) {
                    d.e.b.a.Project.a();
                    d.e.b.a.Project.i();
                    c cVar2 = d.e.b.a.Project;
                    if (cVar2.f9233f >= cVar2.f9232e.size()) {
                        c cVar3 = d.e.b.a.Project;
                        cVar3.f9233f = -1;
                        cVar3.f9234g = 0;
                    }
                    d.e.b.a.Project.l();
                    if (d.e.b.a.Project.f()) {
                        o.e(b());
                        return;
                    } else {
                        n0.c(k0.b((int) R.string.lyric_wait_dwd));
                        return;
                    }
                } else {
                    n0.c(k0.b((int) R.string.lyric_done_edit_lyr));
                    return;
                }
            case R.id.btn_lyric_remove_empty /* 2131296428 */:
                d.e.b.a.Project.f9231d = this.B0.getText().toString().trim();
                d.e.b.a.Project.j();
                this.B0.setText(d.e.b.a.Project.f9231d);
                return;
            default:
                return;
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_lyric_content;
    }
}
