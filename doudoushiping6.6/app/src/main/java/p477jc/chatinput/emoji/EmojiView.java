package p477jc.chatinput.emoji;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0232f;
import android.util.AttributeSet;
import android.widget.ImageView;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import java.util.Iterator;
import p477jc.chatinput.emoji.adapter.PageSetAdapter;
import p477jc.chatinput.emoji.data.PageSetEntity;
import p477jc.chatinput.emoji.widget.AutoHeightLayout;
import p477jc.chatinput.emoji.widget.EmoticonsFuncView;
import p477jc.chatinput.emoji.widget.EmoticonsIndicatorView;
import p477jc.chatinput.emoji.widget.EmoticonsToolBarView;

/* renamed from: jc.chatinput.emoji.EmojiView */
/* loaded from: classes.dex */
public class EmojiView extends AutoHeightLayout implements EmoticonsFuncView.OnEmoticonsPageViewListener, EmoticonsToolBarView.OnToolBarItemClickListener {
    private Context mContext;
    private EmoticonsFuncView mEmoticonsFuncView;
    private EmoticonsIndicatorView mEmoticonsIndicatorView;
    private ImageView tv_delete;

    @Override // p477jc.chatinput.emoji.widget.EmoticonsFuncView.OnEmoticonsPageViewListener
    public void emoticonSetChanged(PageSetEntity pageSetEntity) {
    }

    @Override // p477jc.chatinput.emoji.widget.AutoHeightLayout
    public void onSoftKeyboardHeightChanged(int i) {
    }

    public EmojiView(Context context) {
        super(context, null);
        init(context, null);
    }

    public EmojiView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public EmojiView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        inflate(context, C1908R.C1912layout.jccore_layout_chatinput_emoji, this);
        this.mContext = context;
        this.mEmoticonsFuncView = (EmoticonsFuncView) findViewById(C1908R.C1911id.view_epv);
        this.mEmoticonsIndicatorView = (EmoticonsIndicatorView) findViewById(C1908R.C1911id.view_eiv);
        this.tv_delete = (ImageView) findViewById(C1908R.C1911id.tv_delete);
        this.mEmoticonsFuncView.setOnIndicatorListener(this);
    }

    public void setAdapter(PageSetAdapter pageSetAdapter) {
        ArrayList<PageSetEntity> pageSetEntityList;
        if (!(pageSetAdapter == null || (pageSetEntityList = pageSetAdapter.getPageSetEntityList()) == null)) {
            Iterator<PageSetEntity> it2 = pageSetEntityList.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
        this.mEmoticonsFuncView.setAdapter(pageSetAdapter);
    }

    @Override // p477jc.chatinput.emoji.widget.EmoticonsFuncView.OnEmoticonsPageViewListener
    public void playTo(int i, PageSetEntity pageSetEntity) {
        this.mEmoticonsIndicatorView.playTo(i, pageSetEntity);
    }

    @Override // p477jc.chatinput.emoji.widget.EmoticonsFuncView.OnEmoticonsPageViewListener
    public void playBy(int i, int i2, PageSetEntity pageSetEntity) {
        this.mEmoticonsIndicatorView.playBy(i, i2, pageSetEntity);
    }

    @Override // p477jc.chatinput.emoji.widget.EmoticonsToolBarView.OnToolBarItemClickListener
    public void onToolBarItemClick(PageSetEntity pageSetEntity) {
        this.mEmoticonsFuncView.setCurrentPageSet(pageSetEntity);
    }

    public EmoticonsFuncView getEmoticonsFuncView() {
        return this.mEmoticonsFuncView;
    }

    public ImageView getDelete() {
        return this.tv_delete;
    }
}
