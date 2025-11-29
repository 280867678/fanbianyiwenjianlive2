package d.e.d;

import a.b.a.g0;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.shoujiduoduo.dj.R;

/* compiled from: SelThemeAdapter.java */
/* loaded from: classes.dex */
public class i0 extends RecyclerView.g<b> {

    /* renamed from: c  reason: collision with root package name */
    private Context f8738c;

    /* renamed from: d  reason: collision with root package name */
    private a f8739d;

    /* compiled from: SelThemeAdapter.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(View view, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SelThemeAdapter.java */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.d0 {
        ImageView I;
        TextView J;

        /* compiled from: SelThemeAdapter.java */
        /* loaded from: classes.dex */
        class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i0 f8740a;

            a(i0 i0Var) {
                this.f8740a = i0Var;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i0.this.f8739d != null) {
                    i0.this.f8739d.a(view, b.this.f());
                }
            }
        }

        b(@g0 View view) {
            super(view);
            this.J = (TextView) view.findViewById(R.id.tv_title);
            this.I = (ImageView) view.findViewById(R.id.iv_theme_card);
            view.setOnClickListener(new a(i0.this));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(Context context) {
        this.f8738c = context;
    }

    public int a() {
        return 2;
    }

    public void a(a aVar) {
        this.f8739d = aVar;
    }

    /* renamed from: a */
    public void b(@g0 b bVar, int i2) {
        if (i2 == 0) {
            bVar.J.setText("曜石黑");
            bVar.J.setTextColor(-1);
            bVar.I.setImageResource(R.drawable.theme_default_sample);
            return;
        }
        bVar.J.setText("至尊白");
        bVar.J.setTextColor(-8678757);
        bVar.I.setImageResource(R.drawable.theme_red_sample);
    }

    @g0
    public b b(@g0 ViewGroup viewGroup, int i2) {
        return new b(LayoutInflater.from(this.f8738c).inflate(R.layout.item_card_theme, viewGroup, false));
    }
}
