package p067e.p130f.p131a.p136e.p143e.p144a;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p130f.p131a.p136e.p146f.ISuspensionInterface;

/* renamed from: e.f.a.e.e.a.a */
/* loaded from: classes.dex */
public abstract class BaseIndexBean extends BaseListViewAdapter.C0890c implements ISuspensionInterface {

    /* renamed from: b */
    public String f13242b;

    public String getBaseIndexTag() {
        return this.f13242b;
    }

    @Override // p067e.p130f.p131a.p136e.p146f.ISuspensionInterface
    public String getSuspensionTag() {
        return this.f13242b;
    }

    @Override // p067e.p130f.p131a.p136e.p146f.ISuspensionInterface
    public boolean isShowSuspension() {
        return true;
    }
}
