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

/* loaded from: classes.dex */
public class ListFragment extends Fragment {

    /* renamed from: ba */
    public final Handler f4527ba = new Handler();

    /* renamed from: ca */
    public final Runnable f4528ca = new Runnable() { // from class: androidx.fragment.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListView listView = ListFragment.this.f4531fa;
            listView.focusableViewAvailable(listView);
        }
    };

    /* renamed from: da */
    public final AdapterView.OnItemClickListener f4529da = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.ListFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ListFragment.this.m38313a((ListView) adapterView, view, i, j);
        }
    };

    /* renamed from: ea */
    public ListAdapter f4530ea;

    /* renamed from: fa */
    public ListView f4531fa;

    /* renamed from: ga */
    public View f4532ga;

    /* renamed from: ha */
    public TextView f4533ha;

    /* renamed from: ia */
    public View f4534ia;

    /* renamed from: ja */
    public View f4535ja;

    /* renamed from: ka */
    public CharSequence f4536ka;

    /* renamed from: la */
    public boolean f4537la;

    /* renamed from: Ia */
    public final void m38315Ia() {
        if (this.f4531fa == null) {
            View R = m38794R();
            if (R != null) {
                if (R instanceof ListView) {
                    this.f4531fa = (ListView) R;
                } else {
                    this.f4533ha = (TextView) R.findViewById(16711681);
                    TextView textView = this.f4533ha;
                    if (textView == null) {
                        this.f4532ga = R.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.f4534ia = R.findViewById(16711682);
                    this.f4535ja = R.findViewById(16711683);
                    View findViewById = R.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        this.f4531fa = (ListView) findViewById;
                        View view = this.f4532ga;
                        if (view != null) {
                            this.f4531fa.setEmptyView(view);
                        } else {
                            CharSequence charSequence = this.f4536ka;
                            if (charSequence != null) {
                                this.f4533ha.setText(charSequence);
                                this.f4531fa.setEmptyView(this.f4533ha);
                            }
                        }
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.f4537la = true;
                this.f4531fa.setOnItemClickListener(this.f4529da);
                ListAdapter listAdapter = this.f4530ea;
                if (listAdapter != null) {
                    this.f4530ea = null;
                    m38314a(listAdapter);
                } else if (this.f4534ia != null) {
                    m38312a(false, false);
                }
                this.f4527ba.post(this.f4528ca);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    /* renamed from: a */
    public View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context Ea = m38810Ea();
        FrameLayout frameLayout = new FrameLayout(Ea);
        LinearLayout linearLayout = new LinearLayout(Ea);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(Ea, null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(Ea);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(Ea);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(Ea);
        listView.setId(16908298);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    /* renamed from: a */
    public void m38313a(@NonNull ListView listView, @NonNull View view, int i, long j) {
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f4527ba.removeCallbacks(this.f4528ca);
        this.f4531fa = null;
        this.f4537la = false;
        this.f4535ja = null;
        this.f4534ia = null;
        this.f4532ga = null;
        this.f4533ha = null;
        super.mo9833la();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9235a(@NonNull View view, @Nullable Bundle bundle) {
        super.mo9235a(view, bundle);
        m38315Ia();
    }

    /* renamed from: a */
    public void m38314a(@Nullable ListAdapter listAdapter) {
        boolean z = false;
        boolean z2 = this.f4530ea != null;
        this.f4530ea = listAdapter;
        ListView listView = this.f4531fa;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.f4537la && !z2) {
                if (m38808Fa().getWindowToken() != null) {
                    z = true;
                }
                m38312a(true, z);
            }
        }
    }

    /* renamed from: a */
    public final void m38312a(boolean z, boolean z2) {
        m38315Ia();
        View view = this.f4534ia;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.f4537la != z) {
            this.f4537la = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(m38707l(), 17432577));
                    this.f4535ja.startAnimation(AnimationUtils.loadAnimation(m38707l(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f4535ja.clearAnimation();
                }
                this.f4534ia.setVisibility(8);
                this.f4535ja.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(m38707l(), 17432576));
                this.f4535ja.startAnimation(AnimationUtils.loadAnimation(m38707l(), 17432577));
            } else {
                view.clearAnimation();
                this.f4535ja.clearAnimation();
            }
            this.f4534ia.setVisibility(0);
            this.f4535ja.setVisibility(8);
        }
    }
}
