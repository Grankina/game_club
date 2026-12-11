package linka_pc.game_club.web;

import java.time.LocalDateTime;

public record ErrorResposeDto (
        String message,
        String detailedMessage,
        LocalDateTime errorTime
)
{
}
