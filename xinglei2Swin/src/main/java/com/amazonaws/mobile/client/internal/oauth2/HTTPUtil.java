package com.amazonaws.mobile.client.internal.oauth2;

import com.amazonaws.mobile.client.AWSMobileClient;
import com.amazonaws.mobileconnectors.cognitoauth.exceptions.AuthClientException;
import com.amazonaws.mobileconnectors.cognitoauth.exceptions.AuthServiceException;
import com.amazonaws.util.StringUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Map.Entry;
import javax.net.ssl.HttpsURLConnection;
import kotlin.text.Typography;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONException;
import org.json.JSONObject;

class HTTPUtil {
    HTTPUtil() {
    }

    public static String httpPost(URL url, Map<String, String> map, Map<String, String> map2) throws Exception {
        String str = "UTF-8";
        String str2 = "User-Agent";
        String str3 = AWSMobileClient.USER_AGENT;
        if (url == null || map2 == null || map2.size() < 1) {
            throw new AuthClientException("Invalid http request parameters");
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        DataOutputStream dataOutputStream = null;
        try {
            httpsURLConnection.setRequestMethod(HttpMethods.POST);
            httpsURLConnection.setDoOutput(true);
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpsURLConnection.addRequestProperty("x-amz-user-agent", str3);
            map = new StringBuilder();
            map.append(httpsURLConnection.getRequestProperty(str2));
            map.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            map.append(str3);
            httpsURLConnection.setRequestProperty(str2, map.toString());
            map = new StringBuilder();
            int size = map2.size();
            map2 = map2.entrySet().iterator();
            while (map2.hasNext()) {
                Entry entry2 = (Entry) map2.next();
                map.append(URLEncoder.encode((String) entry2.getKey(), str));
                map.append('=');
                map.append(URLEncoder.encode((String) entry2.getValue(), str));
                int i = size - 1;
                if (size > 1) {
                    map.append(Typography.amp);
                }
                size = i;
            }
            map = map.toString();
            map2 = new DataOutputStream(httpsURLConnection.getOutputStream());
            try {
                map2.writeBytes(map);
                map2.flush();
                httpsURLConnection.getHeaderFields();
                map = httpsURLConnection.getResponseCode();
                if (map < 200 || map >= 500) {
                    throw new AuthServiceException(httpsURLConnection.getResponseMessage());
                }
                if (map < 400) {
                    url = httpsURLConnection.getInputStream();
                } else {
                    url = httpsURLConnection.getErrorStream();
                }
                map = new BufferedReader(new InputStreamReader(url));
                try {
                    url = new StringBuilder();
                    while (true) {
                        str = map.readLine();
                        if (str != null) {
                            url.append(str);
                        } else {
                            url = url.toString();
                            map2.close();
                            map.close();
                            return url;
                        }
                    }
                } catch (Exception e) {
                    url = e;
                    dataOutputStream = map2;
                    try {
                        throw url;
                    } catch (Throwable th) {
                        url = th;
                    }
                } catch (Throwable th2) {
                    url = th2;
                    dataOutputStream = map2;
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (map != null) {
                        map.close();
                    }
                    throw url;
                }
            } catch (Exception e2) {
                url = e2;
                map = null;
                dataOutputStream = map2;
                throw url;
            } catch (Throwable th3) {
                url = th3;
                map = null;
                dataOutputStream = map2;
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (map != null) {
                    map.close();
                }
                throw url;
            }
        } catch (Exception e3) {
            url = e3;
            map = null;
            throw url;
        } catch (Throwable th4) {
            url = th4;
            map = null;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
            if (map != null) {
                map.close();
            }
            throw url;
        }
    }

    public static OAuth2Tokens parseHttpResponse(String str) throws JSONException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Invalid (null) response from Amazon Cognito Auth endpoint");
        }
        JSONObject jSONObject = new JSONObject(str);
        str = jSONObject.optString(TokenResponseFields.ERROR.toString(), null);
        String optString = jSONObject.optString(TokenResponseFields.ERROR_DESCRIPTION.toString(), null);
        String optString2 = jSONObject.optString(TokenResponseFields.ERROR_URI.toString(), null);
        if (str == null) {
            str = jSONObject.optString(TokenResponseFields.EXPIRES_IN.toString());
            return new OAuth2Tokens(jSONObject.getString(TokenResponseFields.ACCESS_TOKEN.toString()), jSONObject.optString(TokenResponseFields.ID_TOKEN.toString(), null), jSONObject.optString(TokenResponseFields.REFRESH_TOKEN.toString(), null), jSONObject.getString(TokenResponseFields.TOKEN_TYPE.toString()), !StringUtils.isBlank(str) ? Long.valueOf(Long.parseLong(str)) : null, Long.valueOf(System.currentTimeMillis() / 1000), jSONObject.optString(OAuth2Constants.SCOPES, null));
        }
        throw new OAuth2Exception("Failed to exchange code for tokens", str, optString, optString2);
    }
}
