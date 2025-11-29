package com.niming.weipa.share;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.weipa.share.widget.BaseShareViewItem;
import com.niming.weipa.share.widget.ShareImageViewItem2;
import com.niming.weipa.share.widget.ShareLinkViewItem;
import com.niming.weipa.share.widget.ShareTextViewItem;

/* loaded from: classes2.dex */
public class ShareViewAdapter extends BaseAdapter<ShareViewModel> {
    private OnClickCell onClickCell;

    /* loaded from: classes2.dex */
    public interface OnClickCell {
        void clickCell(int i);
    }

    public ShareViewAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == 1) {
            ShareImageViewItem2 shareImageViewItem2 = new ShareImageViewItem2(context);
            shareImageViewItem2.addAdapterReference(this);
            return shareImageViewItem2;
        } else if (i == 2) {
            ShareLinkViewItem shareLinkViewItem = new ShareLinkViewItem(context);
            shareLinkViewItem.addAdapterReference(this);
            return shareLinkViewItem;
        } else if (i != 0) {
            return null;
        } else {
            ShareTextViewItem shareTextViewItem = new ShareTextViewItem(context);
            shareTextViewItem.addAdapterReference(this);
            return shareTextViewItem;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onBindView(View view, int i, ShareViewModel shareViewModel) {
        if (view instanceof ShareImageViewItem2) {
            ((ShareImageViewItem2) view).setData(shareViewModel, i);
        } else if (view instanceof ShareTextViewItem) {
            ((ShareTextViewItem) view).setData(shareViewModel, i);
        } else if (view instanceof ShareLinkViewItem) {
            ((ShareLinkViewItem) view).setData(shareViewModel, i);
        }
        ((BaseShareViewItem) view).setOnClickCell(new BaseShareViewItem.OnClickCell() { // from class: com.niming.weipa.share.ShareViewAdapter.1
            @Override // com.niming.weipa.share.widget.BaseShareViewItem.OnClickCell
            public void clickCell(int i2) {
            }
        });
    }

    public void setOnClickCell(OnClickCell onClickCell) {
        this.onClickCell = onClickCell;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    protected IMulItemViewType<ShareViewModel> offerMultiItemViewType() {
        return new IMulItemViewType<ShareViewModel>() { // from class: com.niming.weipa.share.ShareViewAdapter.2
            @Override // com.niming.baseadapter.IMulItemViewType
            public View getItemView(int i) {
                return null;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getViewTypeCount() {
                return 3;
            }

            public int getItemViewType(int i, ShareViewModel shareViewModel) {
                return shareViewModel.getShareType();
            }
        };
    }
}
