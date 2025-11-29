package com.one.cucumber.entity;

import java.util.List;

/* loaded from: classes4.dex */
public class PayModuleBean {
    private List<ActivityFloorDTOListBean> activityFloorDTOList;
    private int activityId;
    private String activityName;
    private String backgroundColor;
    private String backgroundImage;
    private String imageJumpUrl;
    private String imageText;
    private int imageType;
    private String imageUrl;

    public String getImageJumpUrl() {
        return this.imageJumpUrl;
    }

    public void setImageJumpUrl(String str) {
        this.imageJumpUrl = str;
    }

    public String getImageText() {
        return this.imageText;
    }

    public void setImageText(String str) {
        this.imageText = str;
    }

    public int getActivityId() {
        return this.activityId;
    }

    public void setActivityId(int i) {
        this.activityId = i;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public String getBackgroundImage() {
        return this.backgroundImage;
    }

    public void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public int getImageType() {
        return this.imageType;
    }

    public void setImageType(int i) {
        this.imageType = i;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public List<ActivityFloorDTOListBean> getActivityFloorDTOList() {
        return this.activityFloorDTOList;
    }

    public void setActivityFloorDTOList(List<ActivityFloorDTOListBean> list) {
        this.activityFloorDTOList = list;
    }

    /* loaded from: classes4.dex */
    public static class ActivityFloorDTOListBean {
        private int floorId;
        private String floorImage;
        private String floorName;
        private int floorOrder;
        private List<FloorTemplateMovDTOListBean> floorTemplateMovDTOList;
        private FloorTemplateTextDTO floorTemplateTextDTO;
        private int floorType;

        public int getFloorId() {
            return this.floorId;
        }

        public void setFloorId(int i) {
            this.floorId = i;
        }

        public String getFloorImage() {
            return this.floorImage;
        }

        public void setFloorImage(String str) {
            this.floorImage = str;
        }

        public String getFloorName() {
            return this.floorName;
        }

        public void setFloorName(String str) {
            this.floorName = str;
        }

        public int getFloorOrder() {
            return this.floorOrder;
        }

        public void setFloorOrder(int i) {
            this.floorOrder = i;
        }

        public FloorTemplateTextDTO getFloorTemplateTextDTO() {
            return this.floorTemplateTextDTO;
        }

        public void setFloorTemplateTextDTO(FloorTemplateTextDTO floorTemplateTextDTO) {
            this.floorTemplateTextDTO = floorTemplateTextDTO;
        }

        public int getFloorType() {
            return this.floorType;
        }

        public void setFloorType(int i) {
            this.floorType = i;
        }

        public List<FloorTemplateMovDTOListBean> getFloorTemplateMovDTOList() {
            return this.floorTemplateMovDTOList;
        }

        public void setFloorTemplateMovDTOList(List<FloorTemplateMovDTOListBean> list) {
            this.floorTemplateMovDTOList = list;
        }

        /* loaded from: classes4.dex */
        public static class FloorTemplateMovDTOListBean {
            private List<PayMovieBean> templateMovDetailDTOList;
            private int templateMovId;
            private int templateOrder;
            private int templateType;

            public int getTemplateMovId() {
                return this.templateMovId;
            }

            public void setTemplateMovId(int i) {
                this.templateMovId = i;
            }

            public int getTemplateOrder() {
                return this.templateOrder;
            }

            public void setTemplateOrder(int i) {
                this.templateOrder = i;
            }

            public int getTemplateType() {
                return this.templateType;
            }

            public void setTemplateType(int i) {
                this.templateType = i;
            }

            public List<PayMovieBean> getTemplateMovDetailDTOList() {
                return this.templateMovDetailDTOList;
            }

            public void setTemplateMovDetailDTOList(List<PayMovieBean> list) {
                this.templateMovDetailDTOList = list;
            }
        }

        /* loaded from: classes4.dex */
        public static class FloorTemplateTextDTO {
            private String content;
            private String imageUrl;
            private int templateTextId;
            private String title;

            public String getContent() {
                return this.content;
            }

            public void setContent(String str) {
                this.content = str;
            }

            public String getImageUrl() {
                return this.imageUrl;
            }

            public void setImageUrl(String str) {
                this.imageUrl = str;
            }

            public int getTemplateTextId() {
                return this.templateTextId;
            }

            public void setTemplateTextId(int i) {
                this.templateTextId = i;
            }

            public String getTitle() {
                return this.title;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }
    }
}
