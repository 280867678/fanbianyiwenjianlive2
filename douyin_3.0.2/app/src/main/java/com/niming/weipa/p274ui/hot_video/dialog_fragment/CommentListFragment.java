package com.niming.weipa.p274ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.base.AbstractC4808a;

/* renamed from: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment */
/* loaded from: classes2.dex */
public class CommentListFragment extends AbstractC4808a {

    /* renamed from: j */
    private InputMessageDialogFragment2 f27827j;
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
    public int mo6860i() {
        return R.layout.fragment_comment_list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    public static CommentListFragment m7942s() {
        Bundle bundle = new Bundle();
        CommentListFragment commentListFragment = new CommentListFragment();
        commentListFragment.setArguments(bundle);
        return commentListFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f27827j = InputMessageDialogFragment2.m7917i();
        this.f27827j.m7918a(new OnSendMessageClickListener() { // from class: com.niming.weipa.ui.hot_video.dialog_fragment.CommentListFragment.1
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
                ToastUtils.m26597a(str);
            }
        });
        this.tvTitle.setText("test comment title");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    @OnClick({R.id.rl_bottom})
    public void onViewClicked() {
        this.f27827j.show(getChildFragmentManager(), this.f27827j.getClass().getSimpleName());
    }
}
