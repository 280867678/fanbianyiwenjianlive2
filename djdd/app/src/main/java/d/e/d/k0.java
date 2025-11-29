package d.e.d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.d0;
import com.duoduo.util.f0;
import com.duoduo.util.j;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.q;
import com.duoduo.util.w0.o;
import com.shoujiduoduo.dj.R;
import d.e.d.u0.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SkinMgrWnd.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class k0 extends com.duoduo.ui.widgets.a implements AdapterView.OnItemClickListener, View.OnClickListener {
    public static final int DEFAULT_SKIN_ALPHA = 30;
    public static final int DEFAULT_SKIN_BLACK_ID = 7;
    public static final int DEFAULT_SKIN_ID = 0;
    public static final int DEFAULT_SKIN_RED_ID = 31;
    public static final int DIY_SKIN_ID = 1;
    public static final int THEME_BLACK = 2;
    public static final int THEME_DEFAULT = 1;
    public static final int THEME_RED = 3;
    private static final String t = d.e.b.a.a() + "/dj/skins/";

    /* renamed from: k  reason: collision with root package name */
    private GridView f8861k;
    private CheckBox l;
    private i m;
    private RootActivity n;
    private View o;
    private View p;
    private View q;
    private SeekBar r;
    private View.OnClickListener s = new g(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            k0.this.h();
        }
    }

    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    class b implements View.OnTouchListener {
        b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            f0.b(com.duoduo.util.g.SP_CUR_ALPHA, seekBar.getProgress());
            int a2 = f0.a(com.duoduo.util.g.SP_CUR_SKIN, 0);
            if (!(a2 == 0 || a2 == 7)) {
                RootActivity.a(k0.this.n.a(), a2);
            }
            k0.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class e implements b.AbstractC0255b {
        e() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // d.e.d.u0.b.AbstractC0255b
        public void a(int i2, Bitmap bitmap) {
            if (i2 != 0 || bitmap == null) {
                n0.a(App.d().getString(R.string.ui_sel_pic_fail) + i2);
                return;
            }
            d.e.d.u0.b.a(k0.b(1), bitmap);
            f0.b(com.duoduo.util.g.SP_CUR_SKIN, 1);
            RootActivity.a(k0.this.n.a(), 1);
            k0.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class f implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f8868a;

        f(List list) {
            this.f8868a = list;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            k0.this.m.c(this.f8868a);
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            JSONArray optJSONArray;
            if (i2 == 200 && str != null) {
                try {
                    optJSONArray = new JSONObject(str).optJSONArray("List");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObject = optJSONArray.getJSONObject(i3);
                        h hVar = new h(k0.this, null);
                        hVar.f8872a = jSONObject.getInt("Id");
                        hVar.f8873b = jSONObject.getString(d.e.b.e.c.NAME);
                        if (hVar.f8872a != 31) {
                            this.f8868a.add(hVar);
                        }
                    }
                    k0.this.m.c(this.f8868a);
                }
            }
        }
    }

    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    private class g implements View.OnClickListener {

        /* compiled from: SkinMgrWnd.java */
        /* loaded from: classes.dex */
        class a implements d0.f {
            a() {
            }

            @Override // com.duoduo.util.d0.f
            public void a() {
            }

            @Override // com.duoduo.util.d0.f
            public void onGranted() {
                k0.this.j();
            }
        }

        private g() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_diy_skin) {
                d0.a((Activity) k0.this.n, new a(), com.duoduo.util.k0.b((int) R.string.permission_purpose_diy_skin));
            } else if (id == R.id.skin_mgr_blur) {
                k0.this.e();
            }
        }

        /* synthetic */ g(k0 k0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        public int f8872a;

        /* renamed from: b  reason: collision with root package name */
        public String f8873b;

        private h() {
        }

        /* synthetic */ h(k0 k0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class i extends d.e.d.h1.b<h> {

        /* compiled from: SkinMgrWnd.java */
        /* loaded from: classes.dex */
        private class a {

            /* renamed from: a  reason: collision with root package name */
            View f8876a;

            /* renamed from: b  reason: collision with root package name */
            TextView f8877b;

            /* renamed from: c  reason: collision with root package name */
            ImageView f8878c;

            private a() {
            }

            /* synthetic */ a(i iVar, a aVar) {
                this();
            }
        }

        i(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            a aVar;
            h item = getItem(i2);
            if (view == null) {
                view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_skin, (ViewGroup) null);
                aVar = new a(this, null);
                aVar.f8878c = (ImageView) view.findViewById(R.id.skin_subnail);
                aVar.f8876a = view.findViewById(R.id.is_cur_skin);
                aVar.f8877b = (TextView) view.findViewById(R.id.skin_name);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.f8877b.setText(item.f8873b);
            int i3 = item.f8872a;
            if (i3 == 0) {
                aVar.f8878c.setImageResource(R.drawable.theme_subnai_defaut);
            } else if (i3 == 7) {
                aVar.f8878c.setImageResource(R.drawable.theme_subnai_black);
            } else if (i3 == 1) {
                com.duoduo.util.u0.b.a("file://" + k0.b(1), aVar.f8878c);
            } else {
                com.duoduo.util.u0.b.a(k0.t + "th_" + item.f8872a + ".jpg", aVar.f8878c);
            }
            if (f0.a(com.duoduo.util.g.SP_CUR_SKIN, 0) == item.f8872a) {
                aVar.f8876a.setVisibility(0);
            } else {
                aVar.f8876a.setVisibility(8);
            }
            return view;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private k0(RootActivity rootActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_skin_mgr, (ViewGroup) null), -1, -1);
        this.n = rootActivity;
        this.m = new i(this.n);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new a());
        setTouchInterceptor(new b());
        c(getContentView());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Application, com.duoduo.dj.App] */
    private List<h> f() {
        ArrayList arrayList = new ArrayList();
        if (p.p(b(1))) {
            h hVar = new h(this, null);
            hVar.f8872a = 1;
            hVar.f8873b = App.d().getString(R.string.ui_custom_skin);
            arrayList.add(hVar);
        }
        q.a(d.e.b.c.w(), new f(arrayList));
        return arrayList;
    }

    private void g() {
        this.l.setTextColor(j.a.e.a.d.e().a(R.color.mine_list_item_title));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
    }

    private void i() {
        c();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
    public void j() {
        double b2 = j.b((Context) App.d());
        Double.isNaN(b2);
        double c2 = j.c((Context) App.d());
        Double.isNaN(c2);
        int i2 = (int) (((b2 * 1.0d) / c2) * 720.0d);
        d.e.d.u0.b.a().a(this.n, 720, i2, 720, i2, new e());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z = false;
        int i2 = 1;
        this.o.setSelected(view.getId() == R.id.tv_theme_default);
        this.q.setSelected(view.getId() == R.id.tv_theme_black);
        View view2 = this.p;
        if (view.getId() == R.id.tv_theme_red) {
            z = true;
        }
        view2.setSelected(z);
        int id = view.getId();
        if (id == R.id.tv_theme_black) {
            i2 = 2;
        } else if (id == R.id.tv_theme_red) {
            i2 = 3;
        }
        a(i2);
        dismiss();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        c(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SkinMgrWnd.java */
    /* loaded from: classes.dex */
    public class d implements com.duoduo.util.w0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8865a;

        d(int i2) {
            this.f8865a = i2;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.b
        public void a(IOException iOException) {
            n0.d(App.d().getString(R.string.ui_dwd_skin_fail));
            o0.a("" + this.f8865a, "下载失败");
        }

        @Override // com.duoduo.util.w0.b
        public void a(File file) {
            RootActivity.a(k0.this.n.a(), this.f8865a);
            f0.b(com.duoduo.util.g.SP_CUR_SKIN, this.f8865a);
            o0.a("" + this.f8865a, "换肤成功");
        }
    }

    public static k0 a(RootActivity rootActivity) {
        return new k0(rootActivity);
    }

    private void c(View view) {
        a(view);
        this.l = (CheckBox) view.findViewById(R.id.skin_mgr_blur);
        this.l.setChecked(f0.a(com.duoduo.util.g.SP_SKIN_BLUR, false));
        this.l.setOnClickListener(this.s);
        view.findViewById(R.id.btn_diy_skin).setOnClickListener(this.s);
        this.f8861k = (GridView) view.findViewById(R.id.lv_skin_list);
        this.f8861k.setAdapter((ListAdapter) this.m);
        this.f8861k.setOnItemClickListener(this);
        this.o = view.findViewById(R.id.tv_theme_default);
        this.p = view.findViewById(R.id.tv_theme_red);
        this.q = view.findViewById(R.id.tv_theme_black);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        boolean z = true;
        int a2 = f0.a(com.duoduo.util.g.SP_CUR_THEME_ID, 1);
        this.o.setSelected(a2 == 1);
        this.q.setSelected(a2 == 2);
        View view2 = this.p;
        if (a2 != 3) {
            z = false;
        }
        view2.setSelected(z);
        this.r = (SeekBar) view.findViewById(R.id.sb_alpha);
        this.r.setMax(100);
        this.r.setProgress(f0.a(com.duoduo.util.g.SP_CUR_ALPHA, 30));
        this.r.setOnSeekBarChangeListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        boolean z = !f0.a(com.duoduo.util.g.SP_SKIN_BLUR, false);
        f0.b(com.duoduo.util.g.SP_SKIN_BLUR, z);
        this.l.setChecked(z);
        RootActivity.a(this.n.a(), f0.a(com.duoduo.util.g.SP_CUR_SKIN, 0));
        this.m.d();
    }

    public void b(View view) {
        showAtLocation(view, 81, 0, 0);
        g();
        i();
    }

    public void a(int i2) {
        f0.b(com.duoduo.util.g.SP_CUR_THEME_ID, i2);
        if (i2 == 3) {
            f0.b(com.duoduo.util.g.SP_CUR_SKIN, 31);
            f0.b(com.duoduo.util.g.SP_CUR_ALPHA, 70);
        } else if (i2 == 2) {
            f0.b(com.duoduo.util.g.SP_CUR_SKIN, 7);
            f0.b(com.duoduo.util.g.SP_CUR_ALPHA, 30);
        } else {
            f0.b(com.duoduo.util.g.SP_CUR_SKIN, 0);
            f0.b(com.duoduo.util.g.SP_CUR_ALPHA, 30);
        }
        RootActivity.b(this.n.a(), i2);
    }

    public static String b(int i2) {
        return com.duoduo.util.i.a(10) + i2 + ".jpgd";
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.app.Application, com.duoduo.dj.App] */
    private void c(int i2) {
        h item = this.m.getItem(i2);
        if (item != null) {
            int i3 = item.f8872a;
            if (i3 == 0 || i3 == 7) {
                RootActivity.a(this.n.a(), i3);
                f0.b(com.duoduo.util.g.SP_CUR_SKIN, i3);
                o0.a("" + i3, "默认皮肤");
                dismiss();
                return;
            }
            String b2 = b(i3);
            if (p.p(b2)) {
                RootActivity.a(this.n.a(), i3);
                f0.b(com.duoduo.util.g.SP_CUR_SKIN, i3);
                o0.a("" + i3, "已下载");
                dismiss();
            } else if (!NetworkStateUtil.l()) {
                n0.d(App.d().getString(R.string.ui_nonet_dwd_skin_fail));
                o0.a("" + i3, f.c.j.a.ERRMSG_NO_NETWORK);
            } else {
                n0.d(App.d().getString(R.string.ui_downloading_skin));
                q.a(t + i3 + ".jpg", b2, new d(i3));
                dismiss();
            }
        }
    }
}
