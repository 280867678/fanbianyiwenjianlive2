package com.limit.cache.p348ui.page.chat;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.limit.cache.p346h.C5651b0;
import com.limit.cache.p348ui.page.chat.emoji.C5981a;
import com.limit.cache.p348ui.page.chat.emoji.C5982b;
import com.limit.cache.p348ui.page.chat.emoji.C5983c;
import com.limit.cache.p348ui.page.chat.emoji.EmojiAdapter;
import com.limit.cache.p348ui.widget.chat.IndicatorView;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p082b.p083a.p084a.p086b.C1440a;

/* renamed from: com.limit.cache.ui.page.chat.i */
/* loaded from: classes.dex */
public class C5987i {

    /* renamed from: a */
    private Activity f24268a;

    /* renamed from: b */
    private LinearLayout f24269b;

    /* renamed from: c */
    private RelativeLayout f24270c;

    /* renamed from: d */
    private LinearLayout f24271d;

    /* renamed from: e */
    private LinearLayout f24272e;

    /* renamed from: f */
    private Button f24273f;

    /* renamed from: g */
    private View f24274g;

    /* renamed from: h */
    private Button f24275h;

    /* renamed from: i */
    private EditText f24276i;

    /* renamed from: j */
    private InputMethodManager f24277j;

    /* renamed from: k */
    private SharedPreferences f24278k;

    /* renamed from: l */
    private ImageView f24279l;

    /* renamed from: m */
    private List<C5981a> f24280m;

    /* renamed from: com.limit.cache.ui.page.chat.i$a */
    /* loaded from: classes.dex */
    class C5988a implements BaseQuickAdapter.OnItemClickListener {
        C5988a() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            if (((C5981a) baseQuickAdapter.getData().get(i)).m6806b() == 0) {
                C5987i.this.f24276i.dispatchKeyEvent(new KeyEvent(0, 67));
            } else {
                C5987i.this.f24276i.append(((C5981a) baseQuickAdapter.getData().get(i)).m6805c());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.chat.i$b */
    /* loaded from: classes.dex */
    class C5989b extends ViewPager.C0840n {

        /* renamed from: a */
        final /* synthetic */ IndicatorView f24282a;

        C5989b(IndicatorView indicatorView) {
            this.f24282a = indicatorView;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
            this.f24282a.setCurrentIndicator(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.chat.i$c */
    /* loaded from: classes.dex */
    class C5990c implements TextWatcher {
        C5990c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (C5987i.this.f24276i.getText().toString().trim().length() > 0) {
                C5987i.this.f24273f.setVisibility(0);
                if (C5987i.this.f24274g == null) {
                    return;
                }
                C5987i.this.f24274g.setVisibility(8);
                return;
            }
            C5987i.this.f24273f.setVisibility(8);
            if (C5987i.this.f24274g == null) {
                return;
            }
            C5987i.this.f24274g.setVisibility(0);
        }
    }

    /* renamed from: com.limit.cache.ui.page.chat.i$d */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5991d implements View.OnClickListener {
        View$OnClickListenerC5991d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5987i.this.f24276i.clearFocus();
            if (!C5987i.this.f24271d.isShown()) {
                if (C5987i.this.f24272e != null && C5987i.this.f24272e.isShown()) {
                    C5987i.this.m6789K();
                    C5987i.this.m6799A();
                    C5987i.this.m6761y();
                    return;
                }
            } else if (C5987i.this.f24271d.isShown() && C5987i.this.f24272e != null && !C5987i.this.f24272e.isShown()) {
                C5987i.this.f24279l.setImageResource(R.mipmap.ic_emoji);
                if (C5987i.this.f24270c.isShown()) {
                    C5987i.this.m6791I();
                    C5987i.this.m6760z(true);
                } else if (!C5987i.this.m6796D()) {
                    C5987i.this.m6790J();
                    return;
                } else {
                    C5987i.this.m6791I();
                    C5987i.this.m6790J();
                }
                C5987i.this.m6793G();
                return;
            }
            C5987i.this.m6789K();
            C5987i.this.m6799A();
            C5987i.this.m6761y();
            if (C5987i.this.f24270c.isShown()) {
                C5987i.this.m6791I();
                C5987i.this.m6760z(true);
            } else if (!C5987i.this.m6796D()) {
                C5987i.this.m6790J();
                return;
            } else {
                C5987i.this.m6791I();
                C5987i.this.m6790J();
            }
            C5987i.this.m6793G();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.chat.i$e */
    /* loaded from: classes.dex */
    public class RunnableC5992e implements Runnable {
        RunnableC5992e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5987i.this.f24277j.showSoftInput(C5987i.this.f24276i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.chat.i$f */
    /* loaded from: classes.dex */
    public class RunnableC5993f implements Runnable {
        RunnableC5993f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((LinearLayout.LayoutParams) C5987i.this.f24269b.getLayoutParams()).weight = 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m6799A() {
        LinearLayout linearLayout = this.f24272e;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public /* synthetic */ boolean m6794F(View view, MotionEvent motionEvent) {
        if (this.f24270c.isShown()) {
            m6791I();
            m6760z(true);
            this.f24279l.setImageResource(R.mipmap.ic_emoji);
            this.f24276i.postDelayed(new Runnable() { // from class: com.limit.cache.ui.page.chat.c
                @Override // java.lang.Runnable
                public final void run() {
                    C5987i.this.m6792H();
                }
            }, 200L);
        }
        this.f24276i.clearFocus();
        C5651b0.m7693b(this.f24268a, view);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m6791I() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f24269b.getLayoutParams();
        layoutParams.height = this.f24269b.getHeight();
        layoutParams.weight = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m6790J() {
        int m6762x = m6762x();
        if (m6762x == 0) {
            m6762x = this.f24278k.getInt("soft_input_height", m6764v(SubsamplingScaleImageView.ORIENTATION_270));
        }
        m6798B();
        this.f24270c.getLayoutParams().height = m6762x;
        this.f24270c.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m6789K() {
        this.f24271d.setVisibility(0);
        this.f24279l.setImageResource(R.mipmap.ic_emoji);
    }

    /* renamed from: N */
    public static C5987i m6786N(Activity activity) {
        C5987i c5987i = new C5987i();
        c5987i.f24268a = activity;
        c5987i.f24277j = (InputMethodManager) activity.getSystemService("input_method");
        c5987i.f24278k = activity.getSharedPreferences("com.chat.ui", 0);
        return c5987i;
    }

    /* renamed from: x */
    private int m6762x() {
        Rect rect = new Rect();
        this.f24268a.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int height = this.f24268a.getWindow().getDecorView().getRootView().getHeight() - rect.bottom;
        if (m6797C(this.f24268a)) {
            height -= m6763w(this.f24268a);
        }
        if (height > 0) {
            this.f24278k.edit().putInt("soft_input_height", height).apply();
        }
        return height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m6761y() {
        Button button = this.f24275h;
        if (button != null) {
            button.setVisibility(8);
        }
        this.f24276i.setVisibility(0);
    }

    /* renamed from: B */
    public void m6798B() {
        this.f24277j.hideSoftInputFromWindow(this.f24276i.getWindowToken(), 0);
    }

    /* renamed from: C */
    public boolean m6797C(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                viewGroup.getChildAt(i).getContext().getPackageName();
                if (viewGroup.getChildAt(i).getId() != -1 && "navigationBarBackground".equals(activity.getResources().getResourceEntryName(viewGroup.getChildAt(i).getId()))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    public boolean m6796D() {
        return m6762x() != 0;
    }

    /* renamed from: L */
    public void m6788L() {
        this.f24276i.requestFocus();
        this.f24276i.post(new RunnableC5992e());
    }

    /* renamed from: M */
    public void m6792H() {
        this.f24276i.postDelayed(new RunnableC5993f(), 200L);
    }

    /* renamed from: o */
    public C5987i m6771o(RelativeLayout relativeLayout) {
        this.f24270c = relativeLayout;
        return this;
    }

    /* renamed from: p */
    public C5987i m6770p(LinearLayout linearLayout) {
        this.f24269b = linearLayout;
        return this;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: q */
    public C5987i m6769q(EditText editText) {
        this.f24276i = editText;
        editText.requestFocus();
        this.f24276i.setOnTouchListener(new View.OnTouchListener() { // from class: com.limit.cache.ui.page.chat.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C5987i.this.m6794F(view, motionEvent);
            }
        });
        this.f24276i.addTextChangedListener(new C5990c());
        return this;
    }

    /* renamed from: r */
    public C5987i m6768r() {
        EmojiAdapter emojiAdapter;
        this.f24280m = C5982b.m6800c().m6801b();
        LinearLayout linearLayout = (LinearLayout) this.f24268a.findViewById(R.id.home_emoji);
        ViewPager viewPager = (ViewPager) this.f24268a.findViewById(R.id.vp_emoji);
        IndicatorView indicatorView = (IndicatorView) this.f24268a.findViewById(R.id.ind_emoji);
        new LinearLayout.LayoutParams(-1, -2);
        LayoutInflater from = LayoutInflater.from(this.f24268a);
        C5981a c5981a = new C5981a();
        c5981a.m6804d(0);
        c5981a.m6803e(0);
        int ceil = (int) Math.ceil((this.f24280m.size() * 1.0d) / 21.0d);
        C1440a.m21757a("" + ceil);
        int i = 1;
        while (i < ceil + 1) {
            List<C5981a> list = this.f24280m;
            list.add(i == ceil ? list.size() : (i * 21) - 1, c5981a);
            C1440a.m21757a("添加次数" + i);
            i++;
        }
        int ceil2 = (int) Math.ceil((this.f24280m.size() * 1.0d) / 21);
        C1440a.m21757a("总共的页数:" + ceil2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < ceil2; i2++) {
            RecyclerView recyclerView = (RecyclerView) from.inflate(R.layout.item_emoji_vprecy, (ViewGroup) viewPager, false);
            recyclerView.setLayoutManager(new GridLayoutManager(this.f24268a, 7));
            if (i2 == ceil2 - 1) {
                List<C5981a> list2 = this.f24280m;
                emojiAdapter = new EmojiAdapter(list2.subList(i2 * 21, list2.size()), i2, 21);
            } else {
                emojiAdapter = new EmojiAdapter(this.f24280m.subList(i2 * 21, (i2 + 1) * 21), i2, 21);
            }
            emojiAdapter.setOnItemClickListener(new C5988a());
            recyclerView.setAdapter(emojiAdapter);
            arrayList.add(recyclerView);
        }
        viewPager.setAdapter(new C5983c(arrayList));
        indicatorView.setIndicatorCount(viewPager.getAdapter().mo4974e());
        indicatorView.setCurrentIndicator(viewPager.getCurrentItem());
        viewPager.addOnPageChangeListener(new C5989b(indicatorView));
        return this;
    }

    /* renamed from: s */
    public C5987i m6767s(LinearLayout linearLayout) {
        this.f24271d = linearLayout;
        return this;
    }

    /* renamed from: t */
    public C5987i m6766t(ImageView imageView) {
        this.f24279l = imageView;
        imageView.setOnClickListener(new View$OnClickListenerC5991d());
        return this;
    }

    /* renamed from: u */
    public C5987i m6765u(Button button) {
        this.f24273f = button;
        return this;
    }

    /* renamed from: v */
    public int m6764v(int i) {
        return (int) ((i * this.f24268a.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: w */
    public int m6763w(Context context) {
        Resources resources;
        int identifier;
        if (context != null && (identifier = (resources = context.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: z */
    public void m6760z(boolean z) {
        if (this.f24270c.isShown()) {
            this.f24270c.setVisibility(8);
            if (!z) {
                return;
            }
            m6788L();
        }
    }
}
