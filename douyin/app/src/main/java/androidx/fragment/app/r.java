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

/* compiled from: ListFragment.java */
/* loaded from: classes.dex */
public class r extends Fragment {
    static final int A0 = 16711682;
    static final int B0 = 16711683;
    static final int z0 = 16711681;
    private final Handler o0 = new Handler();
    private final Runnable p0 = new a();
    private final AdapterView.OnItemClickListener q0 = new b();
    ListAdapter r0;
    ListView s0;
    View t0;
    TextView u0;
    View v0;
    View w0;
    CharSequence x0;
    boolean y0;

    /* compiled from: ListFragment.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListView listView = r.this.s0;
            listView.focusableViewAvailable(listView);
        }
    }

    /* compiled from: ListFragment.java */
    /* loaded from: classes.dex */
    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            r.this.a((ListView) adapterView, view, i, j);
        }
    }

    private void b(boolean z, boolean z2) {
        m();
        View view = this.v0;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.y0 != z) {
            this.y0 = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.w0.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.w0.clearAnimation();
                }
                this.v0.setVisibility(8);
                this.w0.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.w0.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.w0.clearAnimation();
            }
            this.v0.setVisibility(0);
            this.w0.setVisibility(8);
        }
    }

    private void m() {
        if (this.s0 == null) {
            View view = getView();
            if (view != null) {
                if (view instanceof ListView) {
                    this.s0 = (ListView) view;
                } else {
                    this.u0 = (TextView) view.findViewById(z0);
                    TextView textView = this.u0;
                    if (textView == null) {
                        this.t0 = view.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.v0 = view.findViewById(A0);
                    this.w0 = view.findViewById(B0);
                    View findViewById = view.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        this.s0 = (ListView) findViewById;
                        View view2 = this.t0;
                        if (view2 != null) {
                            this.s0.setEmptyView(view2);
                        } else {
                            CharSequence charSequence = this.x0;
                            if (charSequence != null) {
                                this.u0.setText(charSequence);
                                this.s0.setEmptyView(this.u0);
                            }
                        }
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.y0 = true;
                this.s0.setOnItemClickListener(this.q0);
                ListAdapter listAdapter = this.r0;
                if (listAdapter != null) {
                    this.r0 = null;
                    a(listAdapter);
                } else if (this.v0 != null) {
                    b(false, false);
                }
                this.o0.post(this.p0);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }

    public void a(@Nullable ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.r0 != null;
        this.r0 = listAdapter;
        ListView listView = this.s0;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.y0 && !z2) {
                if (requireView().getWindowToken() != null) {
                    z = true;
                }
                b(true, z);
            }
        }
    }

    public void a(@NonNull ListView listView, @NonNull View view, int i, long j) {
    }

    public void c(boolean z) {
        b(z, true);
    }

    public void d(boolean z) {
        b(z, false);
    }

    @Nullable
    public ListAdapter h() {
        return this.r0;
    }

    @NonNull
    public ListView i() {
        m();
        return this.s0;
    }

    public long j() {
        m();
        return this.s0.getSelectedItemId();
    }

    public int k() {
        m();
        return this.s0.getSelectedItemPosition();
    }

    @NonNull
    public final ListAdapter l() {
        ListAdapter h = h();
        if (h != null) {
            return h;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context requireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(requireContext);
        LinearLayout linearLayout = new LinearLayout(requireContext);
        linearLayout.setId(A0);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(requireContext, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(requireContext);
        frameLayout2.setId(B0);
        TextView textView = new TextView(requireContext);
        textView.setId(z0);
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
        this.o0.removeCallbacks(this.p0);
        this.s0 = null;
        this.y0 = false;
        this.w0 = null;
        this.v0 = null;
        this.t0 = null;
        this.u0 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        m();
    }

    public void a(int i) {
        m();
        this.s0.setSelection(i);
    }

    public void a(@Nullable CharSequence charSequence) {
        m();
        TextView textView = this.u0;
        if (textView != null) {
            textView.setText(charSequence);
            if (this.x0 == null) {
                this.s0.setEmptyView(this.u0);
            }
            this.x0 = charSequence;
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }
}
