package android.support.p025v4.app;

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

/* renamed from: android.support.v4.app.ListFragment */
/* loaded from: classes.dex */
public class ListFragment extends Fragment {

    /* renamed from: a */
    ListAdapter f1546a;

    /* renamed from: b */
    ListView f1547b;

    /* renamed from: c */
    View f1548c;

    /* renamed from: d */
    TextView f1549d;

    /* renamed from: e */
    View f1550e;

    /* renamed from: f */
    View f1551f;

    /* renamed from: g */
    CharSequence f1552g;

    /* renamed from: h */
    boolean f1553h;

    /* renamed from: i */
    private final Handler f1554i = new Handler();

    /* renamed from: j */
    private final Runnable f1555j = new Runnable() { // from class: android.support.v4.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListFragment.this.f1547b.focusableViewAvailable(ListFragment.this.f1547b);
        }
    };

    /* renamed from: k */
    private final AdapterView.OnItemClickListener f1556k = new AdapterView.OnItemClickListener() { // from class: android.support.v4.app.ListFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.m24890a((ListView) adapterView, view, i, j);
        }
    };

    /* renamed from: a */
    public void m24890a(ListView listView, View view, int i, long j) {
    }

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(context, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(context);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(context);
        listView.setId(16908298);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m24892a();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        this.f1554i.removeCallbacks(this.f1555j);
        this.f1547b = null;
        this.f1553h = false;
        this.f1551f = null;
        this.f1550e = null;
        this.f1548c = null;
        this.f1549d = null;
        super.onDestroyView();
    }

    /* renamed from: a */
    public void m24891a(ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f1546a != null;
        this.f1546a = listAdapter;
        ListView listView = this.f1547b;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.f1553h && !z2) {
                if (getView().getWindowToken() != null) {
                    z = true;
                }
                m24889a(true, z);
            }
        }
    }

    /* renamed from: a */
    private void m24889a(boolean z, boolean z2) {
        m24892a();
        View view = this.f1550e;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.f1553h != z) {
            this.f1553h = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f1551f.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f1551f.clearAnimation();
                }
                this.f1550e.setVisibility(8);
                this.f1551f.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f1551f.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f1551f.clearAnimation();
            }
            this.f1550e.setVisibility(0);
            this.f1551f.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m24892a() {
        if (this.f1547b == null) {
            View view = getView();
            if (view != null) {
                if (view instanceof ListView) {
                    this.f1547b = (ListView) view;
                } else {
                    this.f1549d = (TextView) view.findViewById(16711681);
                    TextView textView = this.f1549d;
                    if (textView == null) {
                        this.f1548c = view.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.f1550e = view.findViewById(16711682);
                    this.f1551f = view.findViewById(16711683);
                    View findViewById = view.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        this.f1547b = (ListView) findViewById;
                        View view2 = this.f1548c;
                        if (view2 != null) {
                            this.f1547b.setEmptyView(view2);
                        } else {
                            CharSequence charSequence = this.f1552g;
                            if (charSequence != null) {
                                this.f1549d.setText(charSequence);
                                this.f1547b.setEmptyView(this.f1549d);
                            }
                        }
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.f1553h = true;
                this.f1547b.setOnItemClickListener(this.f1556k);
                ListAdapter listAdapter = this.f1546a;
                if (listAdapter != null) {
                    this.f1546a = null;
                    m24891a(listAdapter);
                } else if (this.f1550e != null) {
                    m24889a(false, false);
                }
                this.f1554i.post(this.f1555j);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }
}
