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
    private final Handler f3032a = new Handler();

    /* renamed from: b */
    private final Runnable f3033b = new RunnableC0527a();

    /* renamed from: c */
    private final AdapterView.OnItemClickListener f3034c = new C0528b();

    /* renamed from: d */
    ListAdapter f3035d;

    /* renamed from: e */
    ListView f3036e;

    /* renamed from: f */
    View f3037f;

    /* renamed from: g */
    TextView f3038g;

    /* renamed from: h */
    View f3039h;

    /* renamed from: i */
    View f3040i;

    /* renamed from: j */
    CharSequence f3041j;

    /* renamed from: k */
    boolean f3042k;

    /* renamed from: androidx.fragment.app.ListFragment$a */
    /* loaded from: classes.dex */
    class RunnableC0527a implements Runnable {
        RunnableC0527a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = ListFragment.this.f3036e;
            listView.focusableViewAvailable(listView);
        }
    }

    /* renamed from: androidx.fragment.app.ListFragment$b */
    /* loaded from: classes.dex */
    class C0528b implements AdapterView.OnItemClickListener {
        C0528b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.mo3219J((ListView) adapterView, view, i, j);
        }
    }

    /* renamed from: I */
    private void m2837I() {
        if (this.f3036e != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f3036e = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f3038g = textView;
            if (textView == null) {
                this.f3037f = view.findViewById(16908292);
            } else {
                textView.setVisibility(8);
            }
            this.f3039h = view.findViewById(16711682);
            this.f3040i = view.findViewById(16711683);
            View findViewById = view.findViewById(16908298);
            if (!(findViewById instanceof ListView)) {
                if (findViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) findViewById;
            this.f3036e = listView;
            View view2 = this.f3037f;
            if (view2 == null) {
                CharSequence charSequence = this.f3041j;
                if (charSequence != null) {
                    this.f3038g.setText(charSequence);
                    listView = this.f3036e;
                    view2 = this.f3038g;
                }
            }
            listView.setEmptyView(view2);
        }
        this.f3042k = true;
        this.f3036e.setOnItemClickListener(this.f3034c);
        ListAdapter listAdapter = this.f3035d;
        if (listAdapter != null) {
            this.f3035d = null;
            mo3220K(listAdapter);
        } else if (this.f3039h != null) {
            m2838L(false, false);
        }
        this.f3032a.post(this.f3033b);
    }

    /* renamed from: L */
    private void m2838L(boolean z, boolean z2) {
        m2837I();
        View view = this.f3039h;
        if (view != null) {
            if (this.f3042k == z) {
                return;
            }
            this.f3042k = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f3040i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f3040i.clearAnimation();
                }
                this.f3039h.setVisibility(8);
                this.f3040i.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f3040i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f3040i.clearAnimation();
            }
            this.f3039h.setVisibility(0);
            this.f3040i.setVisibility(8);
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    /* renamed from: J */
    public void mo3219J(ListView listView, View view, int i, long j) {
    }

    /* renamed from: K */
    public void mo3220K(ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f3035d != null;
        this.f3035d = listAdapter;
        ListView listView = this.f3036e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f3042k || z2) {
                return;
            }
            if (requireView().getWindowToken() != null) {
                z = true;
            }
            m2838L(true, z);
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
        this.f3032a.removeCallbacks(this.f3033b);
        this.f3036e = null;
        this.f3042k = false;
        this.f3040i = null;
        this.f3039h = null;
        this.f3037f = null;
        this.f3038g = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m2837I();
    }
}
