package d.e.d.i1;

import android.annotation.SuppressLint;
import android.graphics.drawable.BitmapDrawable;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.duoduo.data.model.i;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.util.j;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GiftDetailWnd.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
public class d extends PopupWindow {
    private static final String o = "GiftDetailWnd";

    /* renamed from: a  reason: collision with root package name */
    protected View f8793a;

    /* renamed from: b  reason: collision with root package name */
    private View f8794b;

    /* renamed from: c  reason: collision with root package name */
    private View f8795c;

    /* renamed from: d  reason: collision with root package name */
    private View f8796d;

    /* renamed from: e  reason: collision with root package name */
    private GridView f8797e;

    /* renamed from: f  reason: collision with root package name */
    private g f8798f;

    /* renamed from: g  reason: collision with root package name */
    private i f8799g;

    /* renamed from: h  reason: collision with root package name */
    private int f8800h;

    /* renamed from: i  reason: collision with root package name */
    private v f8801i;

    /* renamed from: j  reason: collision with root package name */
    private String f8802j;
    private FragmentActivity m;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8803k = false;
    protected boolean l = false;
    private View.OnClickListener n = new f(this, null);

    /* compiled from: GiftDetailWnd.java */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            d.this.c();
        }
    }

    /* compiled from: GiftDetailWnd.java */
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
    /* compiled from: GiftDetailWnd.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8806a;

        c(com.duoduo.util.w0.f fVar) {
            this.f8806a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(d.o, "缓存榜单获取成功：" + this.f8806a.g());
            d.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDetailWnd.java */
    /* renamed from: d.e.d.i1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0245d implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8808a;

        C0245d(com.duoduo.util.w0.f fVar) {
            this.f8808a = fVar;
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(d.o, "网络榜单获取成功：" + this.f8808a.g());
            d.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftDetailWnd.java */
    /* loaded from: classes.dex */
    public class e implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f8810a;

        e(com.duoduo.util.w0.f fVar) {
            this.f8810a = fVar;
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(d.o, "榜单获取失败：" + this.f8810a.g());
            d dVar = d.this;
            if (!dVar.l) {
                dVar.f8794b.setVisibility(8);
                d.this.f8795c.setVisibility(0);
                d.this.f8803k = false;
                d.this.f8793a.setVisibility(8);
                d.this.f8796d.setVisibility(8);
            }
        }
    }

    /* compiled from: GiftDetailWnd.java */
    /* loaded from: classes.dex */
    private class f implements View.OnClickListener {
        private f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            view.getId();
        }

        /* synthetic */ f(d dVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GiftDetailWnd.java */
    /* loaded from: classes.dex */
    public static class g extends d.e.d.h1.b<i> {
        /* synthetic */ g(FragmentActivity fragmentActivity, a aVar) {
            this(fragmentActivity);
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View inflate = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_gift, viewGroup, false);
            i item = getItem(i2);
            com.duoduo.util.u0.b.c(item.a(50), (ImageView) inflate.findViewById(R.id.tv_gift_icon), R.drawable.ic_gift_l);
            ((TextView) inflate.findViewById(R.id.tv_price)).setText("×" + item.n);
            return inflate;
        }

        private g(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    private d(FragmentActivity fragmentActivity) {
        super(LayoutInflater.from(App.d()).inflate(R.layout.popwindow_gift_detail, (ViewGroup) null), -1, -2);
        this.m = fragmentActivity;
        this.f8798f = new g(this.m, null);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new a());
        setTouchInterceptor(new b());
        a(getContentView());
    }

    void a() {
    }

    private void b() {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f8798f.c(new ArrayList());
    }

    private void d() {
        a(false);
    }

    public static d a(FragmentActivity fragmentActivity) {
        return new d(fragmentActivity);
    }

    public void a(View view, String str, int i2, v vVar) {
        this.f8800h = i2;
        this.f8801i = vVar;
        this.f8802j = str;
        int[] a2 = a(view, getContentView());
        a2[0] = a2[0] - 20;
        com.duoduo.util.v0.a.b(o, "x=" + a2[0] + ", y=" + a2[1]);
        showAtLocation(view, 8388659, a2[0], a2[1]);
        a();
        d();
        setFocusable(true);
    }

    private void a(View view) {
        this.f8797e = (GridView) view.findViewById(R.id.lv_gift_list);
        this.f8797e.setAdapter((ListAdapter) this.f8798f);
        this.f8794b = view.findViewById(R.id.state_loading);
        this.f8795c = view.findViewById(R.id.state_loading_error);
        this.f8796d = view.findViewById(R.id.state_no_content);
        view.findViewById(R.id.btn_reload).setOnClickListener(this.n);
        this.f8793a = view.findViewById(R.id.data_view);
    }

    private static int[] a(View view, View view2) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int b2 = j.b(view.getContext());
        int c2 = j.c(view.getContext());
        view2.measure(0, 0);
        int measuredHeight = view2.getMeasuredHeight();
        int measuredWidth = view2.getMeasuredWidth();
        if ((b2 - iArr2[1]) - height < measuredHeight) {
            iArr[0] = c2 - measuredWidth;
            iArr[1] = iArr2[1] - measuredHeight;
        } else {
            iArr[0] = c2 - measuredWidth;
            iArr[1] = iArr2[1] + height;
        }
        return iArr;
    }

    private void a(boolean z) {
        if (z || (!this.f8803k && this.f8794b != null)) {
            this.f8803k = true;
            this.f8794b.setVisibility(0);
            this.f8795c.setVisibility(8);
            this.f8796d.setVisibility(8);
            com.duoduo.util.w0.f c2 = d.e.b.c.c(this.f8802j, this.f8800h, this.f8801i.f3717a);
            if (c2 != null) {
                k.c().a(c2, new c(c2), true, new C0245d(c2), new e(c2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f8794b.setVisibility(8);
            this.f8795c.setVisibility(8);
            this.f8793a.setVisibility(0);
            this.f8796d.setVisibility(8);
            if (!m.b(jSONObject)) {
                try {
                    List<i> a2 = i.a(jSONObject);
                    if (a2 != null && a2.size() > 0) {
                        if (this.f8799g == null) {
                            this.f8799g = a2.get(0);
                        }
                        this.f8798f.c(a2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            this.f8794b.setVisibility(8);
            this.f8795c.setVisibility(0);
            this.f8796d.setVisibility(8);
        }
        this.f8803k = false;
    }
}
