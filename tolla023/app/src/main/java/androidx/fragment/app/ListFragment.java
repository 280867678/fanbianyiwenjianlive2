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

/* loaded from: classes.dex */
public class ListFragment extends Fragment {

    /* renamed from: a */
    private final Handler f3033a = new Handler();

    /* renamed from: b */
    private final Runnable f3034b = new RunnableC0538a();

    /* renamed from: c */
    private final AdapterView.OnItemClickListener f3035c = new C0539b();

    /* renamed from: d */
    ListAdapter f3036d;

    /* renamed from: e */
    ListView f3037e;

    /* renamed from: f */
    View f3038f;

    /* renamed from: g */
    TextView f3039g;

    /* renamed from: h */
    View f3040h;

    /* renamed from: i */
    View f3041i;

    /* renamed from: j */
    CharSequence f3042j;

    /* renamed from: k */
    boolean f3043k;

    /* renamed from: androidx.fragment.app.ListFragment$a */
    /* loaded from: classes.dex */
    class RunnableC0538a implements Runnable {
        RunnableC0538a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = ListFragment.this.f3037e;
            listView.focusableViewAvailable(listView);
        }
    }

    /* renamed from: androidx.fragment.app.ListFragment$b */
    /* loaded from: classes.dex */
    class C0539b implements AdapterView.OnItemClickListener {
        C0539b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.m25351M((ListView) adapterView, view, i, j);
        }
    }

    /* renamed from: L */
    private void m25352L() {
        if (this.f3037e != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f3037e = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f3039g = textView;
            if (textView == null) {
                this.f3038f = view.findViewById(16908292);
            } else {
                textView.setVisibility(8);
            }
            this.f3040h = view.findViewById(16711682);
            this.f3041i = view.findViewById(16711683);
            View findViewById = view.findViewById(16908298);
            if (!(findViewById instanceof ListView)) {
                if (findViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) findViewById;
            this.f3037e = listView;
            View view2 = this.f3038f;
            if (view2 == null) {
                CharSequence charSequence = this.f3042j;
                if (charSequence != null) {
                    this.f3039g.setText(charSequence);
                    listView = this.f3037e;
                    view2 = this.f3039g;
                }
            }
            listView.setEmptyView(view2);
        }
        this.f3043k = true;
        this.f3037e.setOnItemClickListener(this.f3035c);
        ListAdapter listAdapter = this.f3036d;
        if (listAdapter != null) {
            this.f3036d = null;
            m25350O(listAdapter);
        } else if (this.f3040h != null) {
            m25349P(false, false);
        }
        this.f3033a.post(this.f3034b);
    }

    /* renamed from: P */
    private void m25349P(boolean z, boolean z2) {
        m25352L();
        View view = this.f3040h;
        if (view != null) {
            if (this.f3043k == z) {
                return;
            }
            this.f3043k = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f3041i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f3041i.clearAnimation();
                }
                this.f3040h.setVisibility(8);
                this.f3041i.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f3041i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f3041i.clearAnimation();
            }
            this.f3040h.setVisibility(0);
            this.f3041i.setVisibility(8);
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    /* renamed from: M */
    public void m25351M(ListView listView, View view, int i, long j) {
    }

    /* renamed from: O */
    public void m25350O(ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f3036d != null;
        this.f3036d = listAdapter;
        ListView listView = this.f3037e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f3043k || z2) {
                return;
            }
            if (requireView().getWindowToken() != null) {
                z = true;
            }
            m25349P(true, z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context requireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(requireContext);
        LinearLayout linearLayout = new LinearLayout(requireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(requireContext, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(requireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(requireContext);
        textView.setId(16711681);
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
    public void onDestroyView() {
        this.f3033a.removeCallbacks(this.f3034b);
        this.f3037e = null;
        this.f3043k = false;
        this.f3041i = null;
        this.f3040h = null;
        this.f3038f = null;
        this.f3039g = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m25352L();
    }
}
