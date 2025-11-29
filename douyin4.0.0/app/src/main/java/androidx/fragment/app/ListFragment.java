package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: androidx.fragment.app.r */
/* loaded from: classes.dex */
public class ListFragment extends Fragment {

    /* renamed from: a */
    static final int f6688a = 16711681;

    /* renamed from: b */
    static final int f6689b = 16711682;

    /* renamed from: c */
    static final int f6690c = 16711683;

    /* renamed from: d */
    ListAdapter f6691d;

    /* renamed from: e */
    ListView f6692e;

    /* renamed from: f */
    View f6693f;

    /* renamed from: g */
    TextView f6694g;

    /* renamed from: h */
    View f6695h;

    /* renamed from: i */
    View f6696i;

    /* renamed from: j */
    CharSequence f6697j;

    /* renamed from: k */
    boolean f6698k;

    /* renamed from: l */
    private final Handler f6699l = new Handler();

    /* renamed from: m */
    private final Runnable f6700m = new Runnable() { // from class: androidx.fragment.app.r.1
        @Override // java.lang.Runnable
        public void run() {
            ListFragment.this.f6692e.focusableViewAvailable(ListFragment.this.f6692e);
        }
    };

    /* renamed from: n */
    private final AdapterView.OnItemClickListener f6701n = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.r.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.m37449a((ListView) adapterView, view, i, j);
        }
    };

    /* renamed from: a */
    public void m37449a(@NonNull ListView listView, @NonNull View view, int i, long j) {
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context requireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(requireContext);
        LinearLayout linearLayout = new LinearLayout(requireContext);
        linearLayout.setId(f6689b);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(requireContext, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(requireContext);
        frameLayout2.setId(f6690c);
        TextView textView = new TextView(requireContext);
        textView.setId(f6688a);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(requireContext);
        listView.setId(16908298);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m37440f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f6699l.removeCallbacks(this.f6700m);
        this.f6692e = null;
        this.f6698k = false;
        this.f6696i = null;
        this.f6695h = null;
        this.f6693f = null;
        this.f6694g = null;
        super.onDestroyView();
    }

    /* renamed from: a */
    public void m37450a(@Nullable ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f6691d != null;
        this.f6691d = listAdapter;
        ListView listView = this.f6692e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.f6698k && !z2) {
                if (requireView().getWindowToken() != null) {
                    z = true;
                }
                m37446a(true, z);
            }
        }
    }

    /* renamed from: a */
    public void m37451a(int i) {
        m37440f();
        this.f6692e.setSelection(i);
    }

    /* renamed from: a */
    public int m37452a() {
        m37440f();
        return this.f6692e.getSelectedItemPosition();
    }

    /* renamed from: b */
    public long m37445b() {
        m37440f();
        return this.f6692e.getSelectedItemId();
    }

    @NonNull
    /* renamed from: c */
    public ListView m37443c() {
        m37440f();
        return this.f6692e;
    }

    /* renamed from: a */
    public void m37448a(@Nullable CharSequence charSequence) {
        m37440f();
        TextView textView = this.f6694g;
        if (textView != null) {
            textView.setText(charSequence);
            if (this.f6697j == null) {
                this.f6692e.setEmptyView(this.f6694g);
            }
            this.f6697j = charSequence;
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    /* renamed from: a */
    public void m37447a(boolean z) {
        m37446a(z, true);
    }

    /* renamed from: b */
    public void m37444b(boolean z) {
        m37446a(z, false);
    }

    /* renamed from: a */
    private void m37446a(boolean z, boolean z2) {
        m37440f();
        View view = this.f6695h;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.f6698k != z) {
            this.f6698k = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f6696i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f6696i.clearAnimation();
                }
                this.f6695h.setVisibility(8);
                this.f6696i.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f6696i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f6696i.clearAnimation();
            }
            this.f6695h.setVisibility(0);
            this.f6696i.setVisibility(8);
        }
    }

    @Nullable
    /* renamed from: d */
    public ListAdapter m37442d() {
        return this.f6691d;
    }

    @NonNull
    /* renamed from: e */
    public final ListAdapter m37441e() {
        ListAdapter d = m37442d();
        if (d != null) {
            return d;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    /* renamed from: f */
    private void m37440f() {
        if (this.f6692e == null) {
            View view = getView();
            if (view != null) {
                if (view instanceof ListView) {
                    this.f6692e = (ListView) view;
                } else {
                    this.f6694g = (TextView) view.findViewById(f6688a);
                    TextView textView = this.f6694g;
                    if (textView == null) {
                        this.f6693f = view.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.f6695h = view.findViewById(f6689b);
                    this.f6696i = view.findViewById(f6690c);
                    View findViewById = view.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        this.f6692e = (ListView) findViewById;
                        View view2 = this.f6693f;
                        if (view2 != null) {
                            this.f6692e.setEmptyView(view2);
                        } else {
                            CharSequence charSequence = this.f6697j;
                            if (charSequence != null) {
                                this.f6694g.setText(charSequence);
                                this.f6692e.setEmptyView(this.f6694g);
                            }
                        }
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.f6698k = true;
                this.f6692e.setOnItemClickListener(this.f6701n);
                ListAdapter listAdapter = this.f6691d;
                if (listAdapter != null) {
                    this.f6691d = null;
                    m37450a(listAdapter);
                } else if (this.f6695h != null) {
                    m37446a(false, false);
                }
                this.f6699l.post(this.f6700m);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }
}
