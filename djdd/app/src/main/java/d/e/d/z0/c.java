package d.e.d.z0;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.shoujiduoduo.dj.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MVFavoriteAdapter.java */
/* loaded from: classes.dex */
public class c extends RecyclerView.g {

    /* renamed from: c  reason: collision with root package name */
    protected View.OnClickListener f9346c;

    /* renamed from: d  reason: collision with root package name */
    protected d f9347d;

    /* renamed from: e  reason: collision with root package name */
    private Context f9348e;

    /* renamed from: f  reason: collision with root package name */
    private List<Video> f9349f = new ArrayList();

    /* compiled from: MVFavoriteAdapter.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = c.this.f9347d;
            if (dVar != null) {
                dVar.a(view);
            }
        }
    }

    /* compiled from: MVFavoriteAdapter.java */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.d0 {
        ImageView I;
        TextView J;
        View K;

        public b(View view) {
            super(view);
            this.K = view;
            this.I = (ImageView) view.findViewById(R.id.iv_fmv_cover);
            this.J = (TextView) view.findViewById(R.id.tv_fmv_fav);
            Drawable drawable = c.this.f9348e.getResources().getDrawable(R.drawable.ic_cnt_fav);
            drawable.setBounds(0, 0, 40, 40);
            this.J.setCompoundDrawables(drawable, null, null, null);
        }
    }

    /* compiled from: MVFavoriteAdapter.java */
    /* renamed from: d.e.d.z0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0276c extends RecyclerView.n {

        /* renamed from: a  reason: collision with root package name */
        private int f9351a;

        /* renamed from: b  reason: collision with root package name */
        private int f9352b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f9353c;

        public C0276c(int i2, int i3, boolean z) {
            this.f9351a = i2;
            this.f9352b = i3;
            this.f9353c = z;
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            int e2 = recyclerView.e(view);
            int i2 = this.f9351a;
            int i3 = e2 % i2;
            if (this.f9353c) {
                int i4 = this.f9352b;
                rect.left = i4 - ((i3 * i4) / i2);
                rect.right = ((i3 + 1) * i4) / i2;
                if (e2 < i2) {
                    rect.top = i4;
                }
                rect.bottom = this.f9352b;
                return;
            }
            int i5 = this.f9352b;
            rect.left = (i3 * i5) / i2;
            rect.right = i5 - (((i3 + 1) * i5) / i2);
            if (e2 >= i2) {
                rect.top = i5;
            }
        }
    }

    /* compiled from: MVFavoriteAdapter.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(View view);
    }

    public c(Context context) {
        this.f9348e = context;
    }

    public RecyclerView.d0 b(ViewGroup viewGroup, int i2) {
        View inflate = LayoutInflater.from(this.f9348e).inflate(R.layout.list_item_fmv, viewGroup, false);
        inflate.setOnClickListener(new a());
        return new b(inflate);
    }

    public void e() {
        this.f9349f.clear();
        d();
    }

    public int f() {
        return this.f9349f.size();
    }

    public List<Video> g() {
        return this.f9349f;
    }

    public void a(List<Video> list) {
        this.f9349f.clear();
        if (list != null) {
            this.f9349f.addAll(list);
        }
        d();
    }

    public Video f(int i2) {
        return this.f9349f.get(i2);
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
        a(i2, (b) d0Var);
    }

    public void a(View.OnClickListener onClickListener) {
        this.f9346c = onClickListener;
    }

    public void a(d dVar) {
        this.f9347d = dVar;
    }

    public int a() {
        return this.f9349f.size();
    }

    private void a(int i2, b bVar) {
        Video video = this.f9349f.get(i2);
        bVar.K.setTag(Integer.valueOf(i2));
        bVar.J.setText(String.valueOf(video.n));
        com.duoduo.util.u0.b.b(video.f(), bVar.I, R.drawable.def_img);
    }
}
