package com.seven.movie.commonservice.live.bean;

import java.util.List;

public class ActorRanking {
    public List<String> charmAvatarList;
    public List<String> strengthAvatarList;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActorRanking{charmAvatarList=");
        stringBuilder.append(this.charmAvatarList);
        stringBuilder.append(", strengthAvatarList=");
        stringBuilder.append(this.strengthAvatarList);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
