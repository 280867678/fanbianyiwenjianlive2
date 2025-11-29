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
import com.niming.weipa.model.UserInfo;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment */
/* loaded from: classes2.dex */
public class CommentListDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f27811b;

    /* renamed from: c */
    AbstractC5103a f27812c;

    /* renamed from: d */
    private InputMessageDialogFragment f27813d;

    /* renamed from: e */
    private CommentListAdapter f27814e;

    /* renamed from: f */
    private UserInfo f27815f;

    /* renamed from: g */
    private VideoInfo f27816g;

    /* renamed from: h */
    private int f27817h = 1;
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

    /* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5103a {
        /* renamed from: a */
        void m7944a();

        /* renamed from: b */
        void m7943b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_comment_list;
    }

    /* renamed from: b */
    static /* synthetic */ int m7953b(CommentListDialogFragment commentListDialogFragment) {
        int i = commentListDialogFragment.f27817h;
        commentListDialogFragment.f27817h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m7948g(CommentListDialogFragment commentListDialogFragment) {
        int i = commentListDialogFragment.f27817h;
        commentListDialogFragment.f27817h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static CommentListDialogFragment m7959a(VideoInfo videoInfo) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("userInfo2", videoInfo);
        CommentListDialogFragment commentListDialogFragment = new CommentListDialogFragment();
        commentListDialogFragment.setArguments(bundle);
        return commentListDialogFragment;
    }

    /* renamed from: i */
    public UserInfo m7947i() {
        return (UserInfo) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26848d, (Class<Object>) UserInfo.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f27816g = (VideoInfo) bundle.getSerializable("userInfo2");
        this.f27815f = m7947i();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f27811b = ButterKnife.m30466a(this, view);
        this.f27813d = InputMessageDialogFragment.m7921i();
        this.f27813d.m7924a(new OnSendMessageClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment.1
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
                CommentListDialogFragment.this.m7954a(str);
            }
        });
        this.tvTitle.setText("评论列表");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f27814e = new CommentListAdapter(getActivity());
        this.recyclerView.setAdapter(this.f27814e);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                CommentListDialogFragment.this.f27817h = 1;
                CommentListDialogFragment.this.m7945k();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                CommentListDialogFragment.m7953b(CommentListDialogFragment.this);
                CommentListDialogFragment.this.m7945k();
            }
        });
        m7945k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7954a(String str) {
        HttpHelper.m9008a().m8989a(this.f27816g.getId(), str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ToastUtils.m26597a("评论成功");
                    Comment comment = (Comment) JSONUtil.m9779a(result.getResult(), Comment.class);
                    if (CommentListDialogFragment.this.f27815f != null) {
                        comment.setName(CommentListDialogFragment.this.f27815f.getName());
                        comment.setNikename(CommentListDialogFragment.this.f27815f.getNikename());
                        comment.setCoverPath(CommentListDialogFragment.this.f27815f.getCover_path());
                    }
                    CommentListDialogFragment.this.f27814e.insert(0, comment);
                    CommentListDialogFragment.this.recyclerView.m32926e(0);
                    CommentListDialogFragment.this.f27813d.m7920j();
                    CommentListDialogFragment.this.f27813d.dismissAllowingStateLoss();
                    if (CommentListDialogFragment.this.f27812c != null) {
                        CommentListDialogFragment.this.f27812c.m7944a();
                        return;
                    }
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* renamed from: a */
    public void m7958a(AbstractC5103a aVar) {
        this.f27812c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m7945k() {
        HttpHelper.m9008a().m8997a(this.f27816g.getId(), this.f27817h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListDialogFragment.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getResultStr("data"), Comment.class);
                    if (CommentListDialogFragment.this.f27817h == 1) {
                        CommentListDialogFragment.this.f27814e.replaceAll(b);
                    } else {
                        CommentListDialogFragment.this.f27814e.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            CommentListDialogFragment.m7948g(CommentListDialogFragment.this);
                        }
                    }
                    if (CommentListDialogFragment.this.refreshLayout != null) {
                        CommentListDialogFragment.this.refreshLayout.mo5905q();
                        CommentListDialogFragment.this.refreshLayout.mo5907p();
                    }
                    if (CommentListDialogFragment.this.f27812c != null) {
                        CommentListDialogFragment.this.f27812c.m7943b();
                    }
                }
            }
        });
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
        this.f27811b.unbind();
    }

    @OnClick({R.id.rl_bottom})
    public void onViewClicked() {
        m7946j();
    }

    /* renamed from: j */
    public void m7946j() {
        this.f27813d.show(getChildFragmentManager(), this.f27813d.getClass().getSimpleName());
    }
}
