package com.p440wj.rebound.p441ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TableLayout;
import android.widget.TextView;
import com.p440wj.rebound.AbstractC16645m;
import com.p440wj.rebound.C16637g;
import com.p440wj.rebound.C16639i;
import com.p440wj.rebound.C16643k;
import com.p440wj.rebound.C16644l;
import com.p440wj.rebound.C16647o;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.wj.rebound.ui.SpringConfiguratorView */
/* loaded from: classes5.dex */
public class SpringConfiguratorView extends FrameLayout {

    /* renamed from: a */
    private static final int f52345a = 100000;

    /* renamed from: b */
    private static final float f52346b = 0.0f;

    /* renamed from: c */
    private static final float f52347c = 200.0f;

    /* renamed from: d */
    private static final float f52348d = 0.0f;

    /* renamed from: e */
    private static final float f52349e = 50.0f;

    /* renamed from: f */
    private static final DecimalFormat f52350f = new DecimalFormat("#.#");

    /* renamed from: g */
    private final C16656d f52351g;

    /* renamed from: h */
    private final List<C16643k> f52352h;

    /* renamed from: i */
    private final C16639i f52353i;

    /* renamed from: j */
    private final float f52354j;

    /* renamed from: k */
    private final float f52355k;

    /* renamed from: l */
    private final C16644l f52356l;

    /* renamed from: m */
    private final int f52357m;

    /* renamed from: n */
    private SeekBar f52358n;

    /* renamed from: o */
    private SeekBar f52359o;

    /* renamed from: p */
    private Spinner f52360p;

    /* renamed from: q */
    private TextView f52361q;

    /* renamed from: r */
    private TextView f52362r;

    /* renamed from: s */
    private C16643k f52363s;

    public SpringConfiguratorView(Context context) {
        this(context, null);
    }

    public SpringConfiguratorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SpringConfiguratorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f52352h = new ArrayList();
        this.f52357m = Color.argb(255, 225, 225, 225);
        C16647o e = C16647o.m22069e();
        this.f52356l = C16644l.m22075a();
        this.f52351g = new C16656d(context);
        Resources resources = getResources();
        this.f52355k = AbstractC16658a.m22038a(40.0f, resources);
        this.f52354j = AbstractC16658a.m22038a(280.0f, resources);
        this.f52353i = e.m22150b();
        this.f52353i.m22115a(1.0d).m22108b(1.0d).m22111a(new C16654b());
        addView(m22058a(context));
        C16655c cVar = new C16655c();
        this.f52358n.setMax(100000);
        this.f52358n.setOnSeekBarChangeListener(cVar);
        this.f52359o.setMax(100000);
        this.f52359o.setOnSeekBarChangeListener(cVar);
        this.f52360p.setAdapter((SpinnerAdapter) this.f52351g);
        this.f52360p.setOnItemSelectedListener(new C16657e());
        m22054b();
        setTranslationY(this.f52354j);
    }

    /* renamed from: a */
    private View m22058a(Context context) {
        Resources resources = getResources();
        int a = AbstractC16658a.m22038a(5.0f, resources);
        int a2 = AbstractC16658a.m22038a(10.0f, resources);
        int a3 = AbstractC16658a.m22038a(20.0f, resources);
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(0, 0, a, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(AbstractC16658a.m22037a(-1, AbstractC16658a.m22038a(300.0f, resources)));
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams a4 = AbstractC16658a.m22039a();
        a4.setMargins(0, a3, 0, 0);
        frameLayout2.setLayoutParams(a4);
        frameLayout2.setBackgroundColor(Color.argb(100, 0, 0, 0));
        frameLayout.addView(frameLayout2);
        this.f52360p = new Spinner(context, 0);
        FrameLayout.LayoutParams d = AbstractC16658a.m22034d();
        d.gravity = 48;
        d.setMargins(a2, a2, a2, 0);
        this.f52360p.setLayoutParams(d);
        frameLayout2.addView(this.f52360p);
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams d2 = AbstractC16658a.m22034d();
        d2.setMargins(0, 0, 0, AbstractC16658a.m22038a(80.0f, resources));
        d2.gravity = 80;
        linearLayout.setLayoutParams(d2);
        linearLayout.setOrientation(1);
        frameLayout2.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context);
        FrameLayout.LayoutParams d3 = AbstractC16658a.m22034d();
        d3.setMargins(a2, a2, a2, a3);
        linearLayout2.setPadding(a2, a2, a2, a2);
        linearLayout2.setLayoutParams(d3);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2);
        this.f52358n = new SeekBar(context);
        this.f52358n.setLayoutParams(layoutParams);
        linearLayout2.addView(this.f52358n);
        this.f52362r = new TextView(getContext());
        this.f52362r.setTextColor(this.f52357m);
        FrameLayout.LayoutParams a5 = AbstractC16658a.m22037a(AbstractC16658a.m22038a((float) f52349e, resources), -1);
        this.f52362r.setGravity(19);
        this.f52362r.setLayoutParams(a5);
        this.f52362r.setMaxLines(1);
        linearLayout2.addView(this.f52362r);
        LinearLayout linearLayout3 = new LinearLayout(context);
        FrameLayout.LayoutParams d4 = AbstractC16658a.m22034d();
        d4.setMargins(a2, a2, a2, a3);
        linearLayout3.setPadding(a2, a2, a2, a2);
        linearLayout3.setLayoutParams(d4);
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3);
        this.f52359o = new SeekBar(context);
        this.f52359o.setLayoutParams(layoutParams);
        linearLayout3.addView(this.f52359o);
        this.f52361q = new TextView(getContext());
        this.f52361q.setTextColor(this.f52357m);
        FrameLayout.LayoutParams a6 = AbstractC16658a.m22037a(AbstractC16658a.m22038a((float) f52349e, resources), -1);
        this.f52361q.setGravity(19);
        this.f52361q.setLayoutParams(a6);
        this.f52361q.setMaxLines(1);
        linearLayout3.addView(this.f52361q);
        View view = new View(context);
        FrameLayout.LayoutParams a7 = AbstractC16658a.m22037a(AbstractC16658a.m22038a(60.0f, resources), AbstractC16658a.m22038a(40.0f, resources));
        a7.gravity = 49;
        view.setLayoutParams(a7);
        view.setOnTouchListener(new View$OnTouchListenerC16653a());
        view.setBackgroundColor(Color.argb(255, 0, 164, 209));
        frameLayout.addView(view);
        return frameLayout;
    }

    /* renamed from: a */
    public void m22059a() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        this.f52353i.m22116a();
    }

    /* renamed from: b */
    public void m22054b() {
        Map<C16643k, String> b = this.f52356l.m22072b();
        this.f52351g.m22041a();
        this.f52352h.clear();
        for (Map.Entry<C16643k, String> entry : b.entrySet()) {
            if (entry.getKey() != C16643k.f52334c) {
                this.f52352h.add(entry.getKey());
                this.f52351g.m22040a(entry.getValue());
            }
        }
        this.f52352h.add(C16643k.f52334c);
        this.f52351g.m22040a(b.get(C16643k.f52334c));
        this.f52351g.notifyDataSetChanged();
        if (this.f52352h.size() > 0) {
            this.f52360p.setSelection(0);
        }
    }

    /* renamed from: com.wj.rebound.ui.SpringConfiguratorView$e */
    /* loaded from: classes5.dex */
    private class C16657e implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        private C16657e() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            SpringConfiguratorView springConfiguratorView = SpringConfiguratorView.this;
            springConfiguratorView.f52363s = (C16643k) springConfiguratorView.f52352h.get(i);
            SpringConfiguratorView springConfiguratorView2 = SpringConfiguratorView.this;
            springConfiguratorView2.m22057a(springConfiguratorView2.f52363s);
        }
    }

    /* renamed from: com.wj.rebound.ui.SpringConfiguratorView$c */
    /* loaded from: classes5.dex */
    private class C16655c implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }

        private C16655c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (seekBar == SpringConfiguratorView.this.f52358n) {
                C16643k kVar = SpringConfiguratorView.this.f52363s;
                double d = ((i * SpringConfiguratorView.f52347c) / 100000.0f) + 0.0f;
                kVar.f52336b = C16637g.m22120a(d);
                String format = SpringConfiguratorView.f52350f.format(d);
                SpringConfiguratorView.this.f52362r.setText("T:" + format);
            }
            if (seekBar == SpringConfiguratorView.this.f52359o) {
                C16643k kVar2 = SpringConfiguratorView.this.f52363s;
                double d2 = ((i * SpringConfiguratorView.f52349e) / 100000.0f) + 0.0f;
                kVar2.f52335a = C16637g.m22118c(d2);
                String format2 = SpringConfiguratorView.f52350f.format(d2);
                SpringConfiguratorView.this.f52361q.setText("F:" + format2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22057a(C16643k kVar) {
        int round = Math.round(((((float) C16637g.m22119b(kVar.f52336b)) - 0.0f) * 100000.0f) / f52347c);
        int round2 = Math.round(((((float) C16637g.m22117d(kVar.f52335a)) - 0.0f) * 100000.0f) / f52349e);
        this.f52358n.setProgress(round);
        this.f52359o.setProgress(round2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wj.rebound.ui.SpringConfiguratorView$a */
    /* loaded from: classes5.dex */
    public class View$OnTouchListenerC16653a implements View.OnTouchListener {
        private View$OnTouchListenerC16653a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            SpringConfiguratorView.this.m22049d();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m22049d() {
        double g = this.f52353i.m22098g();
        C16639i iVar = this.f52353i;
        double d = 1.0d;
        if (g == 1.0d) {
            d = 0.0d;
        }
        iVar.m22108b(d);
    }

    /* renamed from: com.wj.rebound.ui.SpringConfiguratorView$b */
    /* loaded from: classes5.dex */
    private class C16654b implements AbstractC16645m {
        @Override // com.p440wj.rebound.AbstractC16645m
        public void onSpringActivate(C16639i iVar) {
        }

        @Override // com.p440wj.rebound.AbstractC16645m
        public void onSpringAtRest(C16639i iVar) {
        }

        @Override // com.p440wj.rebound.AbstractC16645m
        public void onSpringEndStateChange(C16639i iVar) {
        }

        private C16654b() {
        }

        @Override // com.p440wj.rebound.AbstractC16645m
        public void onSpringUpdate(C16639i iVar) {
            float e = (float) iVar.m22102e();
            float f = SpringConfiguratorView.this.f52355k;
            SpringConfiguratorView.this.setTranslationY((e * (SpringConfiguratorView.this.f52354j - f)) + f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wj.rebound.ui.SpringConfiguratorView$d */
    /* loaded from: classes5.dex */
    public class C16656d extends BaseAdapter {

        /* renamed from: b */
        private final Context f52368b;

        /* renamed from: c */
        private final List<String> f52369c = new ArrayList();

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public C16656d(Context context) {
            this.f52368b = context;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f52369c.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.f52369c.get(i);
        }

        /* renamed from: a */
        public void m22040a(String str) {
            this.f52369c.add(str);
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public void m22041a() {
            this.f52369c.clear();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView;
            if (view == null) {
                textView = new TextView(this.f52368b);
                textView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
                int a = AbstractC16658a.m22038a(12.0f, SpringConfiguratorView.this.getResources());
                textView.setPadding(a, a, a, a);
                textView.setTextColor(SpringConfiguratorView.this.f52357m);
            } else {
                textView = (TextView) view;
            }
            textView.setText(this.f52369c.get(i));
            return textView;
        }
    }
}
