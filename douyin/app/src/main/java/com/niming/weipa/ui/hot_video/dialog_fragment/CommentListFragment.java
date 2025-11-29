package com.niming.weipa.ui.hot_video.dialog_fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ToastUtils;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CommentListFragment extends com.niming.weipa.base.a {
    private InputMessageDialogFragment2 B0;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.rl_bottom)
    RelativeLayout rlBottom;
    @BindView(R.id.rl_title)
    RelativeLayout rlTitle;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    /* loaded from: classes2.dex */
    class a implements e {
        a() {
        }

        @Override // com.niming.weipa.ui.hot_video.dialog_fragment.e
        public void a(boolean z, String str) {
            ToastUtils.d(str);
        }

        @Override // com.niming.weipa.ui.hot_video.dialog_fragment.e
        public void b() {
        }

        @Override // com.niming.weipa.ui.hot_video.dialog_fragment.e
        public void dismiss() {
        }
    }

    public static CommentListFragment t() {
        Bundle bundle = new Bundle();
        CommentListFragment commentListFragment = new CommentListFragment();
        commentListFragment.setArguments(bundle);
        return commentListFragment;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        this.B0 = InputMessageDialogFragment2.o();
        this.B0.a(new a());
        this.tvTitle.setText("test comment title");
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_comment_list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @OnClick({R.id.rl_bottom})
    public void onViewClicked() {
        this.B0.show(getChildFragmentManager(), this.B0.getClass().getSimpleName());
    }
}
