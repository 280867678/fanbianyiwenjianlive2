package com.toad.jcchat.main;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.ServerResponseException;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PromisedMessage;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.MainActivity;
import com.toad.jcchat.main.NewsAdapter;
import com.toad.jcchat.p397a.AbstractC13494a;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.view.MessageActivity;
import com.toad.jcchat.widgets.C13991c;
import java.util.ArrayList;
import p477jc.helper.WeSwipe;

/* loaded from: classes5.dex */
public class NewsFragment extends Fragment implements AbstractC13494a, NewsAdapter.AbstractC13674b {

    /* renamed from: a */
    RecyclerView f47576a;

    /* renamed from: b */
    NewsAdapter f47577b;

    /* renamed from: c */
    TextView f47578c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.toad.jcchat.main.NewsFragment$3 */
    /* loaded from: classes5.dex */
    public class DialogInterface$OnClickListenerC136773 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f47581a;

        DialogInterface$OnClickListenerC136773(int i) {
            this.f47581a = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            MainActivity mainActivity;
            Object b = NewsFragment.this.f47577b.m25827b(this.f47581a);
            if ((b instanceof Topic) && (mainActivity = (MainActivity) NewsFragment.this.getActivity()) != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing() && mainActivity.f47060o != null) {
                final Topic topic = (Topic) b;
                if (topic.isChatSystemType()) {
                    topic.delConversation().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: com.toad.jcchat.main.NewsFragment.3.1
                        /* renamed from: a */
                        public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
                            Log.e("系统消息删除结果", "成功");
                            topic.removeContent();
                            NewsFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.3.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    DialogInterface$OnClickListenerC136773 r0 = DialogInterface$OnClickListenerC136773.this;
                                    NewsFragment.this.f47577b.m25833a(r0.f47581a);
                                    NewsFragment.this.m25817d();
                                }
                            });
                            topic.leave();
                            return null;
                        }
                    }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: com.toad.jcchat.main.NewsFragment.3.2
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public <E extends Exception> PromisedReply<PromisedMessage> onFailure(E e) {
                            Log.e("系统消息删除结果", "失败");
                            JCCoreApplication.showJcToast(e.getMessage());
                            return null;
                        }
                    });
                } else {
                    topic.delConversation().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: com.toad.jcchat.main.NewsFragment.3.3
                        /* renamed from: a */
                        public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
                            Log.e("删除结果", "成功");
                            topic.noteReadStore();
                            topic.removeContent();
                            NewsFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.3.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    DialogInterface$OnClickListenerC136773 r0 = DialogInterface$OnClickListenerC136773.this;
                                    NewsFragment.this.f47577b.m25833a(r0.f47581a);
                                    NewsFragment.this.m25817d();
                                }
                            });
                            topic.leave();
                            return null;
                        }
                    }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: com.toad.jcchat.main.NewsFragment.3.4
                        @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                        public PromisedReply<PromisedMessage> onFailure(Exception exc) {
                            Log.e("删除结果", "失败");
                            if (!(exc instanceof ServerResponseException) || ((ServerResponseException) exc).getCode() != 404) {
                                JCCoreApplication.showJcToast(exc.getMessage());
                                return null;
                            }
                            topic.noteReadStore();
                            topic.removeContent();
                            Cache.getTinode().unregisterTopic(topic);
                            NewsFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.3.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    DialogInterface$OnClickListenerC136773 r0 = DialogInterface$OnClickListenerC136773.this;
                                    NewsFragment.this.f47577b.m25833a(r0.f47581a);
                                    NewsFragment.this.m25817d();
                                }
                            });
                            return null;
                        }
                    });
                }
            }
        }
    }

    /* renamed from: a */
    public static NewsFragment m25825a() {
        return new NewsFragment();
    }

    @Override // com.toad.jcchat.p397a.AbstractC13494a
    /* renamed from: a */
    public void mo25824a(int i) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    NewsFragment.this.m25821b();
                }
            });
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13494a
    /* renamed from: a */
    public void mo25823a(final MsgServerData msgServerData) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    NewsFragment.this.f47577b.m25832a(msgServerData);
                }
            });
        }
    }

    @Override // com.toad.jcchat.p397a.AbstractC13494a
    /* renamed from: a */
    public void mo25822a(final MsgServerPres msgServerPres) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.main.NewsFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    NewsFragment.this.f47577b.m25831a(msgServerPres);
                }
            });
        }
    }

    /* renamed from: b */
    public void m25821b() {
        this.f47577b.m25829a(C13472a.m26100a().m26046m());
    }

    @Override // com.toad.jcchat.main.NewsAdapter.AbstractC13674b
    /* renamed from: b */
    public void mo25820b(int i) {
        try {
            C13472a.m26100a().m26063b(getActivity(), (Topic) this.f47577b.m25827b(i), new AbstractC13499f() { // from class: com.toad.jcchat.main.NewsFragment.2
                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25620a() {
                    NewsFragment.this.startActivity(new Intent(NewsFragment.this.getActivity(), MessageActivity.class));
                }

                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25619a(int i2, String str) {
                    JCCoreApplication.showJcToast(str);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public void m25819c() {
        int i;
        TextView textView;
        if (this.f47577b.getItemCount() > 0) {
            textView = this.f47578c;
            i = 8;
        } else {
            textView = this.f47578c;
            i = 0;
        }
        textView.setVisibility(i);
    }

    @Override // com.toad.jcchat.main.NewsAdapter.AbstractC13674b
    /* renamed from: c */
    public void mo25818c(int i) {
        C13991c.m25455d(getActivity(), new DialogInterface$OnClickListenerC136773(i));
    }

    /* renamed from: d */
    public void m25817d() {
        NewsAdapter newsAdapter = this.f47577b;
        if (newsAdapter != null) {
            int a = newsAdapter.m25834a();
            MainActivity mainActivity = (MainActivity) getActivity();
            if (mainActivity != null && !mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                mainActivity.m26109b(a);
            }
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C13465R.C13469layout.jcchat_main_news, viewGroup, false);
        ((MainActivity) getActivity()).f47060o.mo26021a(this);
        this.f47578c = (TextView) inflate.findViewById(C13465R.C13468id.tv_empty);
        this.f47577b = new NewsAdapter(getActivity(), new ArrayList(), this);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C13465R.C13468id.recycler_view_list);
        this.f47576a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        this.f47576a.setAdapter(this.f47577b);
        WeSwipe.attach(this.f47576a).setType(2);
        this.f47577b.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: com.toad.jcchat.main.NewsFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                super.onChanged();
                NewsFragment.this.m25819c();
                NewsFragment.this.m25817d();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2) {
                super.onItemRangeChanged(i, i2);
                NewsFragment.this.m25819c();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int i, int i2, @AbstractC0209ag Object obj) {
                super.onItemRangeChanged(i, i2, obj);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int i, int i2) {
                super.onItemRangeInserted(i, i2);
                NewsFragment.this.m25819c();
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int i, int i2, int i3) {
                super.onItemRangeMoved(i, i2, i3);
            }

            @Override // android.support.p022v7.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                NewsFragment.this.m25819c();
            }
        });
        m25821b();
        return inflate;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            m25821b();
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        if (C13472a.m26100a().m26045n() > 0) {
            C13472a.m26100a().m26099a(0);
            m25821b();
        } else {
            this.f47577b.notifyDataSetChanged();
        }
        super.onResume();
    }
}
