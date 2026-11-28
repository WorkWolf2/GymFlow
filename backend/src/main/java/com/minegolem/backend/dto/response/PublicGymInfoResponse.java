package com.minegolem.backend.dto.response;

import com.minegolem.backend.domain.entity.Gym;
import java.util.Map;
import java.util.UUID;

public record PublicGymInfoResponse(
    UUID id,
    String name,
    String address,
    String phone,
    String email
) {
    public static PublicGymInfoResponse from(Gym g) {
        if (g == null) return new PublicGymInfoResponse(null, "Palestra", null, null, null);
        Map<String, Object> settings = g.getSettings();
        String configuredName = extractNonBlankString(settings, "asdName");
        String configuredAddress = extractNonBlankString(settings, "asdLegalAddress");
        return new PublicGymInfoResponse(
            g.getId(),
            configuredName != null ? configuredName : g.getName(),
            configuredAddress != null ? configuredAddress : g.getAddress(),
            g.getPhone(),
            g.getEmail()
        );
    }

    private static String extractNonBlankString(Map<String, Object> settings, String key) {
        if (settings == null || !settings.containsKey(key)) return null;
        Object val = settings.get(key);
        if (val == null) return null;
        String str = val.toString().trim();
        return str.isEmpty() ? null : str;
    }
}
