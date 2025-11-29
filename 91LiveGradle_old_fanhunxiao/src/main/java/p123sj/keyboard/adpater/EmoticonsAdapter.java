package p123sj.keyboard.adpater;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.keyboard.view.R$dimen;
import com.keyboard.view.R$id;
import com.keyboard.view.R$layout;
import java.util.ArrayList;
import p123sj.keyboard.data.EmoticonPageEntity;
import p123sj.keyboard.interfaces.EmoticonClickListener;
import p123sj.keyboard.interfaces.EmoticonDisplayListener;

/* renamed from: sj.keyboard.adpater.EmoticonsAdapter */
public class EmoticonsAdapter<T> extends BaseAdapter {
    protected final int DEF_HEIGHTMAXTATIO = 2;
    protected Context mContext;
    protected ArrayList<T> mData = new ArrayList<>();
    protected final int mDefalutItemHeight;
    protected int mDelbtnPosition;
    protected EmoticonPageEntity mEmoticonPageEntity;
    protected LayoutInflater mInflater;
    protected int mItemHeight;
    protected int mItemHeightMax;
    protected double mItemHeightMaxRatio;
    protected int mItemHeightMin;
    protected EmoticonDisplayListener mOnDisPlayListener;
    protected EmoticonClickListener mOnEmoticonClickListener;

    /* renamed from: sj.keyboard.adpater.EmoticonsAdapter$ViewHolder */
    public static class ViewHolder {
        public ImageView iv_emoticon;
        public LinearLayout ly_root;
        public View rootView;
    }

    public long getItemId(int i) {
        return (long) i;
    }

    public EmoticonsAdapter(Context context, EmoticonPageEntity emoticonPageEntity, EmoticonClickListener emoticonClickListener) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mEmoticonPageEntity = emoticonPageEntity;
        this.mOnEmoticonClickListener = emoticonClickListener;
        this.mItemHeightMaxRatio = 2.0d;
        this.mDelbtnPosition = -1;
        int dimension = (int) context.getResources().getDimension(R$dimen.item_emoticon_size_default);
        this.mItemHeight = dimension;
        this.mDefalutItemHeight = dimension;
        this.mData.addAll(emoticonPageEntity.getEmoticonList());
        checkDelBtn(emoticonPageEntity);
    }

    private void checkDelBtn(EmoticonPageEntity emoticonPageEntity) {
        EmoticonPageEntity.DelBtnStatus delBtnStatus = emoticonPageEntity.getDelBtnStatus();
        if (!EmoticonPageEntity.DelBtnStatus.GONE.equals(delBtnStatus)) {
            if (EmoticonPageEntity.DelBtnStatus.FOLLOW.equals(delBtnStatus)) {
                this.mDelbtnPosition = getCount();
                this.mData.add(null);
            } else if (EmoticonPageEntity.DelBtnStatus.LAST.equals(delBtnStatus)) {
                int line = emoticonPageEntity.getLine() * emoticonPageEntity.getRow();
                while (getCount() < line) {
                    this.mData.add(null);
                }
                this.mDelbtnPosition = getCount() - 1;
            }
        }
    }

    public int getCount() {
        ArrayList<T> arrayList = this.mData;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public Object getItem(int i) {
        ArrayList<T> arrayList = this.mData;
        if (arrayList == null) {
            return null;
        }
        return arrayList.get(i);
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        View view2;
        if (view == null) {
            viewHolder = new ViewHolder();
            view2 = this.mInflater.inflate(R$layout.item_emoticon, (ViewGroup) null);
            viewHolder.rootView = view2;
            viewHolder.ly_root = (LinearLayout) view2.findViewById(R$id.ly_root);
            viewHolder.iv_emoticon = (ImageView) view2.findViewById(R$id.iv_emoticon);
            view2.setTag(viewHolder);
        } else {
            view2 = view;
            viewHolder = (ViewHolder) view.getTag();
        }
        bindView(i, viewGroup, viewHolder);
        updateUI(viewHolder, viewGroup);
        return view2;
    }

    /* access modifiers changed from: protected */
    public void bindView(int i, ViewGroup viewGroup, ViewHolder viewHolder) {
        EmoticonDisplayListener emoticonDisplayListener = this.mOnDisPlayListener;
        if (emoticonDisplayListener != null) {
            emoticonDisplayListener.onBindView(i, viewGroup, viewHolder, this.mData.get(i), i == this.mDelbtnPosition);
        }
    }

    /* access modifiers changed from: protected */
    public boolean isDelBtn(int i) {
        return i == this.mDelbtnPosition;
    }

    /* access modifiers changed from: protected */
    public void updateUI(ViewHolder viewHolder, ViewGroup viewGroup) {
        int i = this.mDefalutItemHeight;
        int i2 = this.mItemHeight;
        if (i != i2) {
            viewHolder.iv_emoticon.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        }
        int i3 = this.mItemHeightMax;
        if (i3 == 0) {
            i3 = (int) (((double) this.mItemHeight) * this.mItemHeightMaxRatio);
        }
        this.mItemHeightMax = i3;
        int i4 = this.mItemHeightMin;
        if (i4 == 0) {
            i4 = this.mItemHeight;
        }
        this.mItemHeightMin = i4;
        viewHolder.ly_root.setLayoutParams(new LinearLayout.LayoutParams(-1, Math.max(Math.min(((View) viewGroup.getParent()).getMeasuredHeight() / this.mEmoticonPageEntity.getLine(), this.mItemHeightMax), this.mItemHeightMin)));
    }

    public void setOnDisPlayListener(EmoticonDisplayListener emoticonDisplayListener) {
        this.mOnDisPlayListener = emoticonDisplayListener;
    }

    public void setItemHeightMaxRatio(double d) {
        this.mItemHeightMaxRatio = d;
    }

    public void setItemHeightMax(int i) {
        this.mItemHeightMax = i;
    }

    public void setItemHeightMin(int i) {
        this.mItemHeightMin = i;
    }

    public void setItemHeight(int i) {
        this.mItemHeight = i;
    }

    public void setDelbtnPosition(int i) {
        this.mDelbtnPosition = i;
    }
}
