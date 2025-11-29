package p477jc.baseadapter;

import android.content.Context;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0248v;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.baseadapter.BGAEmptyView */
/* loaded from: classes.dex */
public class BGAEmptyView extends FrameLayout {
    private View mContentView;
    private Delegate mDelegate;
    private View mEmptyView;
    private ImageView mIconIv;
    private TextView mMsgTv;

    /* renamed from: jc.baseadapter.BGAEmptyView$Delegate */
    /* loaded from: classes.dex */
    public interface Delegate {
        void onClickEmptyView(BGAEmptyView bGAEmptyView);

        void onClickIconEmptyView(BGAEmptyView bGAEmptyView);

        void onClickTextEmptyView(BGAEmptyView bGAEmptyView);
    }

    /* renamed from: jc.baseadapter.BGAEmptyView$SimpleDelegate */
    /* loaded from: classes.dex */
    public static class SimpleDelegate implements Delegate {
        @Override // p477jc.baseadapter.BGAEmptyView.Delegate
        public void onClickEmptyView(BGAEmptyView bGAEmptyView) {
        }

        @Override // p477jc.baseadapter.BGAEmptyView.Delegate
        public void onClickIconEmptyView(BGAEmptyView bGAEmptyView) {
        }

        @Override // p477jc.baseadapter.BGAEmptyView.Delegate
        public void onClickTextEmptyView(BGAEmptyView bGAEmptyView) {
        }
    }

    public BGAEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() < 0 || getChildCount() > 2) {
            throw new IllegalStateException(BGAEmptyView.class.getSimpleName() + "只能有一个或两个子控件");
        }
        initView();
        setListener();
        showContentView();
    }

    private void initView() {
        if (getChildCount() == 1) {
            this.mContentView = getChildAt(0);
            View.inflate(getContext(), C1908R.C1912layout.jccore_bga_baseadapter_empty_view, this);
            this.mEmptyView = getViewById(C1908R.C1911id.ll_bga_adapter_empty_view_root);
        } else {
            this.mEmptyView = getChildAt(0);
            this.mContentView = getChildAt(1);
        }
        this.mMsgTv = (TextView) getViewById(C1908R.C1911id.tv_bga_adapter_empty_view_msg);
        this.mIconIv = (ImageView) getViewById(C1908R.C1911id.iv_bga_adapter_empty_view_icon);
    }

    private void setListener() {
        this.mEmptyView.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.baseadapter.BGAEmptyView.1
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                if (BGAEmptyView.this.mDelegate != null) {
                    BGAEmptyView.this.mDelegate.onClickEmptyView(BGAEmptyView.this);
                }
            }
        });
        this.mIconIv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.baseadapter.BGAEmptyView.2
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                if (BGAEmptyView.this.mDelegate != null) {
                    BGAEmptyView.this.mDelegate.onClickIconEmptyView(BGAEmptyView.this);
                }
            }
        });
        this.mMsgTv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.baseadapter.BGAEmptyView.3
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                if (BGAEmptyView.this.mDelegate != null) {
                    BGAEmptyView.this.mDelegate.onClickTextEmptyView(BGAEmptyView.this);
                }
            }
        });
    }

    private void showEmptyView() {
        this.mContentView.setVisibility(8);
        this.mEmptyView.setVisibility(0);
    }

    public void setDelegate(Delegate delegate) {
        this.mDelegate = delegate;
    }

    public void showTextEmptyView(@AbstractC0220ap int i) {
        showTextEmptyView(getResources().getString(i));
    }

    public void showTextEmptyView(String str) {
        this.mIconIv.setVisibility(8);
        this.mMsgTv.setVisibility(0);
        this.mMsgTv.setText(str);
        showEmptyView();
    }

    public void showIconEmptyView(@AbstractC0242p int i) {
        this.mIconIv.setVisibility(0);
        this.mMsgTv.setVisibility(8);
        this.mIconIv.setImageResource(i);
        showEmptyView();
    }

    public void showEmptyView(@AbstractC0220ap int i, @AbstractC0242p int i2) {
        showEmptyView(getResources().getString(i), i2);
    }

    public void showEmptyView(String str, @AbstractC0242p int i) {
        this.mIconIv.setVisibility(0);
        this.mMsgTv.setVisibility(0);
        this.mIconIv.setImageResource(i);
        this.mMsgTv.setText(str);
        showEmptyView();
    }

    public void showContentView() {
        this.mEmptyView.setVisibility(8);
        this.mContentView.setVisibility(0);
    }

    protected <VT extends View> VT getViewById(@AbstractC0248v int i) {
        return (VT) findViewById(i);
    }
}
