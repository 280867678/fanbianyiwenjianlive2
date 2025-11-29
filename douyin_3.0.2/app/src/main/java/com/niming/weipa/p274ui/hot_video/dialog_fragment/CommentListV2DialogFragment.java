package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.Comment;
import com.niming.weipa.model.HomeData;
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment */
/* loaded from: classes2.dex */
public class CommentListV2DialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f27833b;

    /* renamed from: c */
    AbstractC5114a f27834c;

    /* renamed from: d */
    private InputMessageDialogFragment f27835d;

    /* renamed from: e */
    private CommentListAdapter f27836e;

    /* renamed from: f */
    private UserInfo f27837f;

    /* renamed from: g */
    private HomeData f27838g;

    /* renamed from: h */
    private int f27839h = 1;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.rl_bottom)
    RelativeLayout rlBottom;
    @BindView(R.id.rl_title)
    RelativeLayout rlTitle;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    /* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5114a {
        /* renamed from: a */
        void m7926a();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_comment_list;
    }

    /* renamed from: b */
    static /* synthetic */ int m7935b(CommentListV2DialogFragment commentListV2DialogFragment) {
        int i = commentListV2DialogFragment.f27839h;
        commentListV2DialogFragment.f27839h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m7929g(CommentListV2DialogFragment commentListV2DialogFragment) {
        int i = commentListV2DialogFragment.f27839h;
        commentListV2DialogFragment.f27839h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static CommentListV2DialogFragment m7941a(HomeData homeData) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("homeData", homeData);
        CommentListV2DialogFragment commentListV2DialogFragment = new CommentListV2DialogFragment();
        commentListV2DialogFragment.setArguments(bundle);
        return commentListV2DialogFragment;
    }

    /* renamed from: i */
    public UserInfo m7928i() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f27838g = (HomeData) bundle.getSerializable("homeData");
        this.f27837f = m7928i();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27833b = ButterKnife.m30466a(this, view);
        this.f27835d = InputMessageDialogFragment.m7921i();
        this.f27835d.m7924a(new OnSendMessageClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.1
            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: a */
            public void mo7906a() {
            }

            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: b */
            public void mo7904b() {
            }

            @Override // com.niming.weipa.p274ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: a */
            public void mo7905a(boolean z, String str) {
                CommentListV2DialogFragment.this.m7936a(str);
            }
        });
        this.tvTitle.setText("评论列表");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f27836e = new CommentListAdapter(getActivity());
        this.recyclerView.setAdapter(this.f27836e);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                CommentListV2DialogFragment.this.f27839h = 1;
                CommentListV2DialogFragment.this.m7927j();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                CommentListV2DialogFragment.m7935b(CommentListV2DialogFragment.this);
                CommentListV2DialogFragment.this.m7927j();
            }
        });
        m7927j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7936a(String str) {
        if (this.f27838g.getType().equals("v")) {
            HttpHelper.m9008a().m8989a(this.f27838g.getVideo().getId(), str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.4
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        ToastUtils.m26597a("评论成功");
                        Comment comment = (Comment) JSONUtil.m9779a(result.getResult(), Comment.class);
                        if (CommentListV2DialogFragment.this.f27837f != null) {
                            comment.setName(CommentListV2DialogFragment.this.f27837f.getName());
                            comment.setNikename(CommentListV2DialogFragment.this.f27837f.getNikename());
                            comment.setCoverPath(CommentListV2DialogFragment.this.f27837f.getCover_path());
                        }
                        CommentListV2DialogFragment.this.f27836e.insert(0, comment);
                        CommentListV2DialogFragment.this.recyclerView.m32926e(0);
                        CommentListV2DialogFragment.this.f27835d.m7920j();
                        CommentListV2DialogFragment.this.f27835d.dismissAllowingStateLoss();
                        if (CommentListV2DialogFragment.this.f27834c != null) {
                            CommentListV2DialogFragment.this.f27834c.m7926a();
                            return;
                        }
                        return;
                    }
                    ToastUtils.m26597a(result.getMessage());
                }
            });
        } else {
            HttpHelper.m9008a().m8971b(this.f27838g.getAd().getId(), str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.5
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        ToastUtils.m26597a("评论成功");
                        Comment comment = (Comment) JSONUtil.m9779a(result.getResult(), Comment.class);
                        if (CommentListV2DialogFragment.this.f27837f != null) {
                            comment.setName(CommentListV2DialogFragment.this.f27837f.getName());
                            comment.setNikename(CommentListV2DialogFragment.this.f27837f.getNikename());
                            comment.setCoverPath(CommentListV2DialogFragment.this.f27837f.getCover_path());
                        }
                        CommentListV2DialogFragment.this.f27836e.insert(0, comment);
                        CommentListV2DialogFragment.this.recyclerView.m32926e(0);
                        CommentListV2DialogFragment.this.f27835d.m7920j();
                        CommentListV2DialogFragment.this.f27835d.dismissAllowingStateLoss();
                        if (CommentListV2DialogFragment.this.f27834c != null) {
                            CommentListV2DialogFragment.this.f27834c.m7926a();
                            return;
                        }
                        return;
                    }
                    ToastUtils.m26597a(result.getMessage());
                }
            });
        }
    }

    /* renamed from: a */
    public void m7940a(AbstractC5114a aVar) {
        this.f27834c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m7927j() {
        if (this.f27838g.getType().equals("v")) {
            HttpHelper.m9008a().m8997a(this.f27838g.getVideo().getId(), this.f27839h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.6
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        List b = JSONUtil.m9778b(result.getResultStr("data"), Comment.class);
                        if (CommentListV2DialogFragment.this.f27839h == 1) {
                            CommentListV2DialogFragment.this.f27836e.replaceAll(b);
                        } else {
                            CommentListV2DialogFragment.this.f27836e.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                CommentListV2DialogFragment.m7929g(CommentListV2DialogFragment.this);
                            }
                        }
                        if (CommentListV2DialogFragment.this.refreshLayout != null) {
                            CommentListV2DialogFragment.this.refreshLayout.mo5905q();
                            CommentListV2DialogFragment.this.refreshLayout.mo5907p();
                        }
                    }
                }
            });
        } else {
            HttpHelper.m9008a().m8974b(this.f27838g.getAd().getId(), this.f27839h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListV2DialogFragment.7
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        List b = JSONUtil.m9778b(result.getResultStr("data"), Comment.class);
                        if (CommentListV2DialogFragment.this.f27839h == 1) {
                            CommentListV2DialogFragment.this.f27836e.replaceAll(b);
                        } else {
                            CommentListV2DialogFragment.this.f27836e.addAll(b);
                            if (ObjectUtils.m27083a((Collection) b)) {
                                CommentListV2DialogFragment.m7929g(CommentListV2DialogFragment.this);
                            }
                        }
                        if (CommentListV2DialogFragment.this.refreshLayout != null) {
                            CommentListV2DialogFragment.this.refreshLayout.mo5905q();
                            CommentListV2DialogFragment.this.refreshLayout.mo5907p();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return super.mo6223g();
    }

    @Override // androidx.fragment.app.DialogFragment
    public boolean isCancelable() {
        return super.isCancelable();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: e */
    public int mo7932e() {
        int a = ScreenUtils.m26832a();
        View findViewById = getActivity().getWindow().findViewById(16908290);
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        return rect.height() - ((a * 9) / 16);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, 16973833);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f27833b.unbind();
    }

    @OnClick({R.id.rl_bottom})
    public void onViewClicked() {
        this.f27835d.show(getChildFragmentManager(), this.f27835d.getClass().getSimpleName());
    }
}
