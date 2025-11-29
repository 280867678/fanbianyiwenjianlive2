package d.e.d.f1;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shoujiduoduo.dj.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EqAdapter.java */
/* loaded from: classes.dex */
public class a extends RecyclerView.g<b> {

    /* renamed from: c  reason: collision with root package name */
    c f8404c;

    /* renamed from: d  reason: collision with root package name */
    List<f> f8405d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    Context f8406e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqAdapter.java */
    /* renamed from: d.e.d.f1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0228a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f8407a;

        C0228a(f fVar) {
            this.f8407a = fVar;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            d.e.d.f1.c.j().a(this.f8407a.f8432c, (short) (d.e.d.f1.c.j().g() + i2));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            c cVar = a.this.f8404c;
            if (cVar != null) {
                cVar.onProgressChanged(seekBar, 0, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EqAdapter.java */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.d0 {
        TextView I;
        SeekBar J;

        public b(View view) {
            super(view);
            this.I = (TextView) view.findViewById(R.id.tv_hz);
            this.J = (SeekBar) view.findViewById(R.id.sb_equalizer);
        }
    }

    /* compiled from: EqAdapter.java */
    /* loaded from: classes.dex */
    public interface c {
        void onProgressChanged(SeekBar seekBar, int i2, boolean z);
    }

    public a(Context context) {
        this.f8406e = context;
    }

    public long a(int i2) {
        return i2;
    }

    public void a(c cVar) {
        this.f8404c = cVar;
    }

    public void a(List<f> list) {
        if (list != null) {
            this.f8405d.addAll(list);
            d();
        }
    }

    public void b(List<f> list) {
        if (list != null) {
            this.f8405d = list;
            d();
        }
    }

    /* renamed from: a */
    public void b(b bVar, int i2) {
        f fVar = this.f8405d.get(i2);
        int i3 = fVar.f8431b;
        if (i3 > 1000) {
            int i4 = i3 % 1000 == 0 ? i3 / 1000 : (i3 / 1000) + 1;
            TextView textView = bVar.I;
            textView.setText(i4 + "k");
        } else {
            TextView textView2 = bVar.I;
            textView2.setText(i3 + "");
        }
        bVar.J.setMax(d.e.d.f1.c.j().f() - d.e.d.f1.c.j().g());
        bVar.J.setProgress(fVar.f8430a - d.e.d.f1.c.j().g());
        bVar.J.setOnSeekBarChangeListener(new C0228a(fVar));
    }

    public b b(ViewGroup viewGroup, int i2) {
        return new b(LayoutInflater.from(this.f8406e).inflate(R.layout.layout_list_equalizer, viewGroup, false));
    }

    public int a() {
        return this.f8405d.size();
    }
}
