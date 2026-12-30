// package com.bhadri.library_management.dto.response;

// public record BookResponseDTO() {

// }
package com.bhadri.library_management.dto.response;

public record BookResponseDTO(Long id, String title, String isbn, Long authorId, Long totalCopies, Long availableCopies) {

}

