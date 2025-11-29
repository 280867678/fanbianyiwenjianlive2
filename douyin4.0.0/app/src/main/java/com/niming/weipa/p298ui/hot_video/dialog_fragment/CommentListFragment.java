package com.niming.weipa.p298ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.weipa.base.AbstractC5212a;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment */
/* loaded from: classes2.dex */
public class CommentListFragment extends AbstractC5212a {

    /* renamed from: j */
    private InputMessageDialogFragment2 f30780j;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.rl_bottom)
    RelativeLayout rlBottom;
    @BindView(R.id.rl_title)
    RelativeLayout rlTitle;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_comment_list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: r */
    public static CommentListFragment m9018r() {
        Bundle bundle = new Bundle();
        CommentListFragment commentListFragment = new CommentListFragment();
        commentListFragment.setArguments(bundle);
        return commentListFragment;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        this.f30780j = InputMessageDialogFragment2.m9009e();
        this.f30780j.m9010a(new OnSendMessageClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment.1
            @Override // com.niming.weipa.p298ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: a */
            public void mo9000a() {
            }

            @Override // com.niming.weipa.p298ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: b */
            public void mo8998b() {
            }

            @Override // com.niming.weipa.p298ui.hot_video.dialog_fragment.OnSendMessageClickListener
            /* renamed from: a */
            public void mo8999a(boolean z, String str) {
                ToastUtils.m30055a(str);
            }
        });
        this.tvTitle.setText("test comment title");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    @OnClick({R.id.rl_bottom})
    public void onViewClicked() {
        this.f30780j.show(getChildFragmentManager(), this.f30780j.getClass().getSimpleName());
    }
}
