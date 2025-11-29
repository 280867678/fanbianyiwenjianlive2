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
    static final int f5241a = 16711681;

    /* renamed from: b */
    static final int f5242b = 16711682;

    /* renamed from: c */
    static final int f5243c = 16711683;

    /* renamed from: d */
    ListAdapter f5244d;

    /* renamed from: e */
    ListView f5245e;

    /* renamed from: f */
    View f5246f;

    /* renamed from: g */
    TextView f5247g;

    /* renamed from: h */
    View f5248h;

    /* renamed from: i */
    View f5249i;

    /* renamed from: j */
    CharSequence f5250j;

    /* renamed from: k */
    boolean f5251k;

    /* renamed from: l */
    private final Handler f5252l = new Handler();

    /* renamed from: m */
    private final Runnable f5253m = new Runnable() { // from class: androidx.fragment.app.r.1
        @Override // java.lang.Runnable
        public void run() {
            ListFragment.this.f5245e.focusableViewAvailable(ListFragment.this.f5245e);
        }
    };

    /* renamed from: n */
    private final AdapterView.OnItemClickListener f5254n = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.r.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.m33771a((ListView) adapterView, view, i, j);
        }
    };

    /* renamed from: a */
    public void m33771a(@NonNull ListView listView, @NonNull View view, int i, long j) {
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context requireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(requireContext);
        LinearLayout linearLayout = new LinearLayout(requireContext);
        linearLayout.setId(f5242b);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(requireContext, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(requireContext);
        frameLayout2.setId(f5243c);
        TextView textView = new TextView(requireContext);
        textView.setId(f5241a);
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
        m33762f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f5252l.removeCallbacks(this.f5253m);
        this.f5245e = null;
        this.f5251k = false;
        this.f5249i = null;
        this.f5248h = null;
        this.f5246f = null;
        this.f5247g = null;
        super.onDestroyView();
    }

    /* renamed from: a */
    public void m33772a(@Nullable ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f5244d != null;
        this.f5244d = listAdapter;
        ListView listView = this.f5245e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.f5251k && !z2) {
                if (requireView().getWindowToken() != null) {
                    z = true;
                }
                m33768a(true, z);
            }
        }
    }

    /* renamed from: a */
    public void m33773a(int i) {
        m33762f();
        this.f5245e.setSelection(i);
    }

    /* renamed from: a */
    public int m33774a() {
        m33762f();
        return this.f5245e.getSelectedItemPosition();
    }

    /* renamed from: b */
    public long m33767b() {
        m33762f();
        return this.f5245e.getSelectedItemId();
    }

    @NonNull
    /* renamed from: c */
    public ListView m33765c() {
        m33762f();
        return this.f5245e;
    }

    /* renamed from: a */
    public void m33770a(@Nullable CharSequence charSequence) {
        m33762f();
        TextView textView = this.f5247g;
        if (textView != null) {
            textView.setText(charSequence);
            if (this.f5250j == null) {
                this.f5245e.setEmptyView(this.f5247g);
            }
            this.f5250j = charSequence;
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    /* renamed from: a */
    public void m33769a(boolean z) {
        m33768a(z, true);
    }

    /* renamed from: b */
    public void m33766b(boolean z) {
        m33768a(z, false);
    }

    /* renamed from: a */
    private void m33768a(boolean z, boolean z2) {
        m33762f();
        View view = this.f5248h;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.f5251k != z) {
            this.f5251k = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f5249i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f5249i.clearAnimation();
                }
                this.f5248h.setVisibility(8);
                this.f5249i.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f5249i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f5249i.clearAnimation();
            }
            this.f5248h.setVisibility(0);
            this.f5249i.setVisibility(8);
        }
    }

    @Nullable
    /* renamed from: d */
    public ListAdapter m33764d() {
        return this.f5244d;
    }

    @NonNull
    /* renamed from: e */
    public final ListAdapter m33763e() {
        ListAdapter d = m33764d();
        if (d != null) {
            return d;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    /* renamed from: f */
    private void m33762f() {
        if (this.f5245e == null) {
            View view = getView();
            if (view != null) {
                if (view instanceof ListView) {
                    this.f5245e = (ListView) view;
                } else {
                    this.f5247g = (TextView) view.findViewById(f5241a);
                    TextView textView = this.f5247g;
                    if (textView == null) {
                        this.f5246f = view.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.f5248h = view.findViewById(f5242b);
                    this.f5249i = view.findViewById(f5243c);
                    View findViewById = view.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        this.f5245e = (ListView) findViewById;
                        View view2 = this.f5246f;
                        if (view2 != null) {
                            this.f5245e.setEmptyView(view2);
                        } else {
                            CharSequence charSequence = this.f5250j;
                            if (charSequence != null) {
                                this.f5247g.setText(charSequence);
                                this.f5245e.setEmptyView(this.f5247g);
                            }
                        }
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.f5251k = true;
                this.f5245e.setOnItemClickListener(this.f5254n);
                ListAdapter listAdapter = this.f5244d;
                if (listAdapter != null) {
                    this.f5244d = null;
                    m33772a(listAdapter);
                } else if (this.f5248h != null) {
                    m33768a(false, false);
                }
                this.f5252l.post(this.f5253m);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }
}
