package com.lljjcoder.citywheel;

import com.lljjcoder.bean.CustomCityData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class CustomConfig {
    public static final Integer NONE = -1111;
    public String cancelText;
    public String cancelTextColorStr;
    public int cancelTextSize;
    public List<CustomCityData> cityDataList;
    public String confirmText;
    public String confirmTextColorStr;
    public int confirmTextSize;
    public Integer customItemLayout;
    public Integer customItemTextViewId;
    public String defaultCityName;
    public String defaultDistrict;
    public String defaultProvinceName;
    public boolean drawShadows;
    public boolean isCityCyclic;
    public boolean isDistrictCyclic;
    public boolean isProvinceCyclic;
    public boolean isShowBackground;
    public String lineColor;
    public int lineHeigh;
    public String mTitle;
    public WheelType mWheelType;
    public String titleBackgroundColorStr;
    public String titleTextColorStr;
    public int titleTextSize;
    public int visibleItems;

    /* loaded from: classes6.dex */
    public static class Builder {
        public Integer customItemLayout;
        public Integer customItemTextViewId;
        public int visibleItems = 5;
        public boolean isProvinceCyclic = true;
        public boolean isCityCyclic = true;
        public boolean isDistrictCyclic = true;
        public String cancelTextColorStr = "#000000";
        public String cancelText = "取消";
        public int cancelTextSize = 16;
        public String confirmTextColorStr = "#0000FF";
        public String confirmText = "确定";
        public int confirmTextSize = 16;
        public String mTitle = "选择地区";
        public String titleBackgroundColorStr = "#E9E9E9";
        public String titleTextColorStr = "#585858";
        public int titleTextSize = 18;
        public boolean isShowBackground = true;
        public boolean drawShadows = true;
        public String lineColor = "#C7C7C7";
        public WheelType mWheelType = WheelType.PRO_CITY_DIS;
        public int lineHeigh = 3;
        public List<CustomCityData> cityDataList = new ArrayList();
        public String defaultProvinceName = "";
        public String defaultCityName = "";
        public String defaultDistrict = "";

        public CustomConfig build() {
            return new CustomConfig(this);
        }

        public Builder cancelText(String str) {
            this.cancelText = str;
            return this;
        }

        public Builder cancelTextColor(String str) {
            this.cancelTextColorStr = str;
            return this;
        }

        public Builder cancelTextSize(int i) {
            this.cancelTextSize = i;
            return this;
        }

        public Builder city(String str) {
            this.defaultCityName = str;
            return this;
        }

        public Builder cityCyclic(boolean z) {
            this.isCityCyclic = z;
            return this;
        }

        public Builder confirTextColor(String str) {
            this.confirmTextColorStr = str;
            return this;
        }

        public Builder confirmText(String str) {
            this.confirmText = str;
            return this;
        }

        public Builder confirmTextSize(int i) {
            this.confirmTextSize = i;
            return this;
        }

        public Builder district(String str) {
            this.defaultDistrict = str;
            return this;
        }

        public Builder districtCyclic(boolean z) {
            this.isDistrictCyclic = z;
            return this;
        }

        public Builder drawShadows(boolean z) {
            this.drawShadows = z;
            return this;
        }

        public Builder province(String str) {
            this.defaultProvinceName = str;
            return this;
        }

        public Builder provinceCyclic(boolean z) {
            this.isProvinceCyclic = z;
            return this;
        }

        public Builder setCityData(List<CustomCityData> list) {
            this.cityDataList = list;
            return this;
        }

        public Builder setCityWheelType(WheelType wheelType) {
            this.mWheelType = wheelType;
            return this;
        }

        public Builder setCustomItemLayout(Integer num) {
            this.customItemLayout = num;
            return this;
        }

        public Builder setCustomItemTextViewId(Integer num) {
            this.customItemTextViewId = num;
            return this;
        }

        public Builder setLineColor(String str) {
            this.lineColor = str;
            return this;
        }

        public Builder setLineHeigh(int i) {
            this.lineHeigh = i;
            return this;
        }

        public Builder showBackground(boolean z) {
            this.isShowBackground = z;
            return this;
        }

        public Builder title(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder titleBackgroundColor(String str) {
            this.titleBackgroundColorStr = str;
            return this;
        }

        public Builder titleTextColor(String str) {
            this.titleTextColorStr = str;
            return this;
        }

        public Builder titleTextSize(int i) {
            this.titleTextSize = i;
            return this;
        }

        public Builder visibleItemsCount(int i) {
            this.visibleItems = i;
            return this;
        }
    }

    /* loaded from: classes6.dex */
    public enum WheelType {
        PRO,
        PRO_CITY,
        PRO_CITY_DIS
    }

    public CustomConfig(Builder builder) {
        this.visibleItems = 5;
        this.isProvinceCyclic = true;
        this.isCityCyclic = true;
        this.isDistrictCyclic = true;
        this.cancelTextColorStr = "#000000";
        this.cancelText = "取消";
        this.cancelTextSize = 16;
        this.confirmTextColorStr = "#0000FF";
        this.confirmText = "确定";
        this.confirmTextSize = 16;
        this.mTitle = "选择地区";
        this.titleBackgroundColorStr = "#E9E9E9";
        this.titleTextColorStr = "#585858";
        this.titleTextSize = 18;
        this.drawShadows = true;
        this.defaultProvinceName = "";
        this.defaultCityName = "";
        this.defaultDistrict = "";
        this.lineColor = "#C7C7C7";
        this.lineHeigh = 3;
        this.mWheelType = WheelType.PRO_CITY_DIS;
        this.isShowBackground = true;
        this.cityDataList = new ArrayList();
        this.titleBackgroundColorStr = builder.titleBackgroundColorStr;
        this.mTitle = builder.mTitle;
        this.titleTextColorStr = builder.titleTextColorStr;
        this.titleTextSize = builder.titleTextSize;
        this.cancelTextColorStr = builder.cancelTextColorStr;
        this.cancelText = builder.cancelText;
        this.cancelTextSize = builder.cancelTextSize;
        this.confirmTextColorStr = builder.confirmTextColorStr;
        this.confirmText = builder.confirmText;
        this.confirmTextSize = builder.confirmTextSize;
        this.visibleItems = builder.visibleItems;
        this.isProvinceCyclic = builder.isProvinceCyclic;
        this.isDistrictCyclic = builder.isDistrictCyclic;
        this.isCityCyclic = builder.isCityCyclic;
        this.defaultDistrict = builder.defaultDistrict;
        this.defaultCityName = builder.defaultCityName;
        this.defaultProvinceName = builder.defaultProvinceName;
        this.mWheelType = builder.mWheelType;
        this.isShowBackground = builder.isShowBackground;
        this.customItemLayout = builder.customItemLayout;
        this.customItemTextViewId = builder.customItemTextViewId;
        this.drawShadows = builder.drawShadows;
        this.lineColor = builder.lineColor;
        this.lineHeigh = builder.lineHeigh;
        this.cityDataList = builder.cityDataList;
    }

    public String getCancelText() {
        String str = this.cancelText;
        return str == null ? "" : str;
    }

    public String getCancelTextColorStr() {
        String str = this.cancelTextColorStr;
        return str == null ? "" : str;
    }

    public int getCancelTextSize() {
        return this.cancelTextSize;
    }

    public List<CustomCityData> getCityDataList() {
        return this.cityDataList;
    }

    public String getConfirmText() {
        String str = this.confirmText;
        return str == null ? "" : str;
    }

    public String getConfirmTextColorStr() {
        String str = this.confirmTextColorStr;
        return str == null ? "" : str;
    }

    public int getConfirmTextSize() {
        return this.confirmTextSize;
    }

    public Integer getCustomItemLayout() {
        Integer num = this.customItemLayout;
        return num == null ? NONE : num;
    }

    public Integer getCustomItemTextViewId() {
        Integer num = this.customItemTextViewId;
        return num == null ? NONE : num;
    }

    public String getDefaultCityName() {
        String str = this.defaultCityName;
        return str == null ? "" : str;
    }

    public String getDefaultDistrict() {
        String str = this.defaultDistrict;
        return str == null ? "" : str;
    }

    public String getDefaultProvinceName() {
        String str = this.defaultProvinceName;
        return str == null ? "" : str;
    }

    public String getLineColor() {
        String str = this.lineColor;
        return str == null ? "" : str;
    }

    public int getLineHeigh() {
        return this.lineHeigh;
    }

    public String getTitle() {
        String str = this.mTitle;
        return str == null ? "" : str;
    }

    public String getTitleBackgroundColorStr() {
        String str = this.titleBackgroundColorStr;
        return str == null ? "" : str;
    }

    public String getTitleTextColorStr() {
        String str = this.titleTextColorStr;
        return str == null ? "" : str;
    }

    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    public int getVisibleItems() {
        return this.visibleItems;
    }

    public WheelType getWheelType() {
        return this.mWheelType;
    }

    public boolean isCityCyclic() {
        return this.isCityCyclic;
    }

    public boolean isDistrictCyclic() {
        return this.isDistrictCyclic;
    }

    public boolean isDrawShadows() {
        return this.drawShadows;
    }

    public boolean isProvinceCyclic() {
        return this.isProvinceCyclic;
    }

    public boolean isShowBackground() {
        return this.isShowBackground;
    }

    public void setCancelText(String str) {
        this.cancelText = str;
    }

    public void setCancelTextColorStr(String str) {
        this.cancelTextColorStr = str;
    }

    public void setCancelTextSize(int i) {
        this.cancelTextSize = i;
    }

    public void setCityCyclic(boolean z) {
        this.isCityCyclic = z;
    }

    public void setCityDataList(List<CustomCityData> list) {
        this.cityDataList = list;
    }

    public void setConfirmText(String str) {
        this.confirmText = str;
    }

    public void setConfirmTextColorStr(String str) {
        this.confirmTextColorStr = str;
    }

    public void setConfirmTextSize(int i) {
        this.confirmTextSize = i;
    }

    public void setCustomItemLayout(int i) {
        this.customItemLayout = Integer.valueOf(i);
    }

    public void setCustomItemTextViewId(Integer num) {
        this.customItemTextViewId = num;
    }

    public void setDefaultCityName(String str) {
        this.defaultCityName = str;
    }

    public void setDefaultDistrict(String str) {
        this.defaultDistrict = str;
    }

    public void setDefaultProvinceName(String str) {
        this.defaultProvinceName = str;
    }

    public void setDistrictCyclic(boolean z) {
        this.isDistrictCyclic = z;
    }

    public void setDrawShadows(boolean z) {
        this.drawShadows = z;
    }

    public void setLineColor(String str) {
        this.lineColor = str;
    }

    public void setLineHeigh(int i) {
        this.lineHeigh = i;
    }

    public void setProvinceCyclic(boolean z) {
        this.isProvinceCyclic = z;
    }

    public void setShowBackground(boolean z) {
        this.isShowBackground = z;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setTitleBackgroundColorStr(String str) {
        this.titleBackgroundColorStr = str;
    }

    public void setTitleTextColorStr(String str) {
        this.titleTextColorStr = str;
    }

    public void setTitleTextSize(int i) {
        this.titleTextSize = i;
    }

    public void setVisibleItems(int i) {
        this.visibleItems = i;
    }
}
