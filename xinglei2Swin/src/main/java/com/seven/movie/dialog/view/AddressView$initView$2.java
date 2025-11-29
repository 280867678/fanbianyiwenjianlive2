package com.seven.movie.dialog.view;

import android.widget.TextView;
import com.seven.movie.commonres.entity.CityEntity;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.dialog.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/dialog/view/AddressView$initView$2", "Lcom/seven/movie/commonres/widget/WheelView$OnWheelViewListener;", "Lcom/seven/movie/commonres/entity/CityEntity;", "onSelected", "", "selectedIndex", "", "item", "setText", "", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class AddressView$initView$2 implements OnWheelViewListener<CityEntity> {
    final /* synthetic */ AddressView this$0;

    AddressView$initView$2(AddressView addressView) {
        this.this$0 = addressView;
    }

    public void onSelected(int i, @Nullable CityEntity cityEntity) {
        String str = null;
        this.this$0.setCity(cityEntity != null ? cityEntity.getName() : null);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.wvAddressCityArea)).setItems(cityEntity != null ? cityEntity.getArea() : null);
        ((WheelView) this.this$0._$_findCachedViewById(R.id.wvAddressCityArea)).setSeletion(0);
        i = this.this$0;
        if (cityEntity != null) {
            cityEntity = cityEntity.getArea();
            if (cityEntity != null) {
                str = (String) cityEntity.get(0);
            }
        }
        i.setArea(str);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
        textView.setText(this.this$0.getText());
    }

    @Nullable
    public String setText(@Nullable CityEntity cityEntity) {
        if (cityEntity != null) {
            cityEntity = cityEntity.getName();
            if (cityEntity != null) {
                return cityEntity;
            }
        }
        return "";
    }
}
