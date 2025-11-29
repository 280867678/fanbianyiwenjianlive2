package com.amazonaws.mobile.client.internal.oauth2;

public enum OAuth2Client$PKCEMode {
    NONE(""),
    S256("S256");
    
    private String encode;

    private OAuth2Client$PKCEMode(String str) {
        this.encode = str;
    }

    public String toString() {
        return this.encode;
    }

    public boolean equals(OAuth2Client$PKCEMode oAuth2Client$PKCEMode) {
        return oAuth2Client$PKCEMode.encode.equals(this.encode);
    }
}
