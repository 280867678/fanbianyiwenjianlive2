package d.e.d.e1;

import a.b.a.h0;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.duoduo.data.model.s;
import com.duoduo.dj.App;
import com.duoduo.util.i;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w;
import com.duoduo.util.w0.l;
import com.shoujiduoduo.dj.R;
import d.e.b.f.t;
import d.e.b.g.q;
import d.e.d.h1.e;
import d.e.d.o;
import d.e.d.u0.b;
import g.s;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EditSongMenuFragment.java */
/* loaded from: classes.dex */
public class d extends e implements View.OnClickListener {
    public static final String PARAM_KEY_DATA = "ParamKeyData";
    private EditText B0;
    private EditText C0;
    private s D0;
    private View E0;
    private ImageView F0;
    private TextView G0;
    private RadioGroup H0;
    private RadioButton I0;
    private RadioButton J0;
    private int K0;

    /* compiled from: EditSongMenuFragment.java */
    /* loaded from: classes.dex */
    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i2) {
            if (i2 == R.id.rb_private) {
                d.this.K0 = 1;
            } else if (i2 == R.id.rb_public) {
                d.this.K0 = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditSongMenuFragment.java */
    /* loaded from: classes.dex */
    public class c implements b.AbstractC0255b {
        c() {
        }

        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 == 0 && bitmap != null) {
                String str = i.a(11) + "TempSongListCover.jpg";
                d.e.d.u0.b.a(str, bitmap);
                d.this.a(str, bitmap);
            }
        }
    }

    public d() {
        this.f0 = "编辑歌单详情";
    }

    private void E0() {
        d.e.d.u0.b.a().a(b(), 1, 1, 200, 200, new c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.layout_cover) {
            E0();
        } else if (id == R.id.layout_save) {
            String trim = this.B0.getText().toString().trim();
            if (k0.e(trim)) {
                n0.a("歌单标题不能为空");
                return;
            }
            String trim2 = this.C0.getText().toString().trim();
            if (!trim.equals(this.D0.f3701d) || !trim2.equals(this.D0.f3704g) || this.K0 != this.D0.f3708k) {
                a(this.D0.f3707j, trim, trim2, this.K0);
            } else {
                o.b(b());
            }
        }
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_edit_song_menu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditSongMenuFragment.java */
    /* renamed from: d.e.d.e1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0225d implements com.duoduo.util.w0.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f8346a;

        /* compiled from: EditSongMenuFragment.java */
        /* renamed from: d.e.d.e1.d$d$a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.j(q.k().c()).a());
                com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.f(d.this.D0.f3707j, q.k().c()).a());
                i.b.a.c.e().c(new t(d.this.D0.f3707j, t.a.UpdateMenu));
            }
        }

        C0225d(Bitmap bitmap) {
            this.f8346a = bitmap;
        }

        @Override // com.duoduo.util.w0.c
        public void a(IOException iOException) {
            d.this.E0.setVisibility(8);
            n0.c("歌单封面修改失败, 详细信息：" + iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, int i3) {
            String b2 = k0.b((int) R.string.ugc_post_prog_tips);
            double d2 = i2;
            double d3 = i3;
            Double.isNaN(d2);
            Double.isNaN(d3);
            d.this.G0.setText(String.format(b2, (i2 / 1024) + "KB", (i3 / 1024) + "KB", Integer.valueOf((int) ((d2 / d3) * 100.0d))));
        }

        @Override // com.duoduo.util.w0.c
        public void a(int i2, String str) {
            try {
                String c2 = com.duoduo.util.s0.c.c(str);
                if (c2 != null) {
                    JSONObject jSONObject = new JSONObject(c2);
                    if (!jSONObject.has("RetCode") || jSONObject.getInt("RetCode") != 200) {
                        n0.d("歌单封面修改失败：" + c2);
                    } else {
                        d.this.F0.setImageBitmap(this.f8346a);
                        n0.a("歌单封面修改成功");
                        w.a(w.b.NORMAL, new a());
                    }
                } else {
                    n0.d("歌单封面修改失败：" + str);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            d.this.E0.setVisibility(8);
        }
    }

    public void c(@h0 Bundle bundle) {
        d.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.D0 = (s) g2.getSerializable("ParamKeyData");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        this.B0 = (EditText) view.findViewById(R.id.et_title);
        this.C0 = (EditText) view.findViewById(R.id.et_recommend);
        this.B0.setText(this.D0.f3701d);
        this.B0.requestFocus();
        this.C0.setText(this.D0.f3704g);
        this.E0 = view.findViewById(R.id.state_loading);
        this.F0 = (ImageView) view.findViewById(R.id.iv_cover);
        this.G0 = (TextView) view.findViewById(R.id.loading_content);
        com.duoduo.util.u0.b.b(this.D0.c(), this.F0, R.drawable.icon_default_song_menu);
        this.H0 = (RadioGroup) view.findViewById(R.id.rg_private);
        this.I0 = (RadioButton) view.findViewById(R.id.rb_private);
        this.J0 = (RadioButton) view.findViewById(R.id.rb_public);
        this.H0.setOnCheckedChangeListener(new a());
        if (this.D0.f3708k == 0) {
            this.J0.setChecked(true);
        } else {
            this.I0.setChecked(true);
        }
        view.findViewById(R.id.layout_cover).setOnClickListener(this);
        view.findViewById(R.id.layout_tag).setOnClickListener(this);
        view.findViewById(R.id.layout_recommend).setOnClickListener(this);
        view.findViewById(R.id.layout_save).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditSongMenuFragment.java */
    /* loaded from: classes.dex */
    public class b implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8342a;

        /* compiled from: EditSongMenuFragment.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.j(q.k().c()).a());
                com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.f(b.this.f8342a, q.k().c()).a());
                i.b.a.c.e().c(new t(b.this.f8342a, t.a.UpdateMenu));
            }
        }

        b(int i2) {
            this.f8342a = i2;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            d.this.E0.setVisibility(8);
            n0.b(n0.e.Error, String.format("修改失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            d.this.E0.setVisibility(8);
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!k0.e(e2)) {
                l a2 = l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    n0.a("修改成功");
                    o.b(d.this.b());
                    w.a(w.b.NORMAL, new a());
                } else if (i3 == 0) {
                    n0.c("修改失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "修改失败");
                }
            } else {
                n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    public static d a(s sVar) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ParamKeyData", sVar);
        dVar.m(bundle);
        return dVar;
    }

    private void a(int i2, String str, String str2, int i3) {
        if (k0.d(str)) {
            n0.a("您输入的标题含有违规内容，请修正");
        } else if (k0.d(str2)) {
            n0.a("您输入的简介含有违规内容，请修正");
        } else {
            s.a aVar = new s.a();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(d.e.b.e.c.NAME, str);
                jSONObject.put("Desc", str2);
                jSONObject.put("Id", i2);
                jSONObject.put("Private", i3);
                jSONObject.put("User", q.k().b());
                jSONObject.put("UserId", q.k().c());
                jSONObject.put("OpenId", q.k().f8059c.f3718b);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            String jSONObject2 = jSONObject.toString();
            aVar.a("act", "update_list");
            aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
            this.E0.setVisibility(0);
            com.duoduo.util.q.a(d.e.b.c.z(), aVar, new b(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Bitmap bitmap) {
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", this.D0.f3707j);
            jSONObject.put("UserId", q.k().f8059c.f3717a);
            jSONObject.put("OpenId", q.k().f8059c.f3718b);
            hashMap.put("act", "ch_songlist_cover");
            hashMap.put("data", com.duoduo.util.s0.c.h(jSONObject.toString()));
            HashMap hashMap2 = new HashMap();
            if (!k0.e(str)) {
                File file = new File(str);
                try {
                    if (file.exists()) {
                        hashMap2.put("CoverData", file);
                    } else {
                        return;
                    }
                } catch (SecurityException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            com.duoduo.util.q.c(d.e.b.c.C(), hashMap, hashMap2, new C0225d(bitmap));
            this.E0.setVisibility(0);
        } catch (Exception e3) {
            n0.a(k0.b((int) R.string.ugc_message_err_tips) + e3.getMessage());
        }
    }
}
