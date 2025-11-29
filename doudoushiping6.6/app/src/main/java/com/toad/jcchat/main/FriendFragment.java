package com.toad.jcchat.main;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.MainActivity;
import com.toad.jcchat.main.FriendAdapter;
import com.toad.jcchat.p397a.AbstractC13496c;
import com.toad.jcchat.p397a.AbstractC13497d;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.view.MessageActivity;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class FriendFragment extends Fragment implements AbstractC13496c, AbstractC13497d, FriendAdapter.AbstractC13663d {

    /* renamed from: a */
    LoadRecyclerView f47541a;

    /* renamed from: b */
    FriendAdapter f47542b;

    /* renamed from: c */
    TextView f47543c;

    /* renamed from: d */
    SlideBar f47544d;

    /* renamed from: e */
    TextView f47545e;

    /* renamed from: f */
    String f47546f = null;

    /* renamed from: g */
    private Handler f47547g;

    /* renamed from: a */
    public static FriendFragment m25842a() {
        return new FriendFragment();
    }

    @Override // com.toad.jcchat.p397a.AbstractC13496c
    /* renamed from: a */
    public void mo25841a(final int i) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.FriendFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    int i2 = i;
                    if (i2 == 1) {
                        FriendFragment.this.m25838b();
                    } else if (i2 == 2) {
                        FriendFragment.this.f47542b.m25851a();
                    }
                }
            });
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: a */
    public void m25839a(String str) {
        this.f47546f = str;
        if (this.f47547g == null) {
            this.f47547g = new Handler() { // from class: com.toad.jcchat.main.FriendFragment.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 1) {
                        FriendFragment friendFragment = FriendFragment.this;
                        friendFragment.f47545e.setText(friendFragment.f47546f);
                        if (FriendFragment.this.f47545e.getVisibility() != 0) {
                            FriendFragment.this.f47545e.setVisibility(0);
                        }
                        FriendFragment.this.f47547g.removeMessages(2);
                        FriendFragment.this.f47547g.sendEmptyMessageDelayed(2, 500L);
                    } else if (i == 2) {
                        FriendFragment.this.f47545e.setVisibility(8);
                        FriendFragment.this.f47545e.setText("");
                    }
                }
            };
        }
        this.f47547g.sendEmptyMessage(1);
    }

    /* renamed from: b */
    public void m25838b() {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
            this.f47542b.m25848a(C13472a.m26100a().m26049j());
            this.f47542b.getItemCount();
            this.f47543c.setVisibility(8);
        }
    }

    @Override // com.toad.jcchat.main.FriendAdapter.AbstractC13663d
    /* renamed from: b */
    public void mo25837b(int i) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
            if (i == 0) {
                mainActivity.m26106d();
            } else if (i == 1) {
                mainActivity.m26105e();
            } else {
                JCCoreUserData jCCoreUserData = (JCCoreUserData) this.f47542b.m25847b(i);
                if (jCCoreUserData != null) {
                    C13472a.m26100a().m26088a(getActivity(), jCCoreUserData, new AbstractC13499f() { // from class: com.toad.jcchat.main.FriendFragment.4
                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25620a() {
                            FriendFragment.this.startActivity(new Intent(FriendFragment.this.getActivity(), MessageActivity.class));
                        }

                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25619a(int i2, String str) {
                            JCCoreApplication.showJcToast(str);
                        }
                    });
                }
            }
        }
    }

    @Override // com.toad.jcchat.main.FriendAdapter.AbstractC13663d
    /* renamed from: c */
    public void mo25836c(int i) {
        MainActivity mainActivity = (MainActivity) getActivity();
        if (mainActivity != null && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
            mainActivity.m26111a((JCCoreUserData) this.f47542b.m25847b(i));
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13497d
    /* renamed from: d */
    public void mo25835d(int i) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.FriendFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    FriendFragment.this.f47542b.notifyItemChanged(0);
                }
            });
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C13465R.C13469layout.jcchat_main_friend, viewGroup, false);
        MainActivity mainActivity = (MainActivity) getActivity();
        mainActivity.f47060o.mo26019a((AbstractC13497d) this);
        mainActivity.f47060o.mo26020a((AbstractC13496c) this);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) inflate.findViewById(C13465R.C13468id.recycleVieworder);
        this.f47541a = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f47544d = (SlideBar) inflate.findViewById(C13465R.C13468id.slideBar);
        this.f47545e = (TextView) inflate.findViewById(C13465R.C13468id.tvLetter);
        this.f47544d.setOnTouchLetterChangeListenner(new SlideBar.OnTouchLetterChangeListenner() { // from class: com.toad.jcchat.main.FriendFragment.1
            @Override // p477jc.slidebar.SlideBar.OnTouchLetterChangeListenner
            public void onTouchLetterChange(boolean z, String str) {
                FriendFragment.this.f47541a.scrollToPosition(FriendFragment.this.f47542b.m25849a(str));
                FriendFragment.this.m25839a(str);
            }
        });
        FriendAdapter friendAdapter = new FriendAdapter(getContext(), this.f47544d, this);
        this.f47542b = friendAdapter;
        this.f47541a.setAdapter(friendAdapter);
        this.f47543c = (TextView) inflate.findViewById(C13465R.C13468id.tv_empty);
        this.f47541a.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.toad.jcchat.main.FriendFragment.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (recyclerView != null && recyclerView.getChildCount() > 0) {
                    FriendFragment.this.f47544d.setLetter(FriendFragment.this.f47542b.m25850a(((RecyclerView.LayoutParams) recyclerView.getChildAt(0).getLayoutParams()).getViewAdapterPosition()));
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            m25838b();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        if (!isHidden()) {
            m25838b();
        }
        super.onResume();
    }
}
