class Place {
  final int placeId;
  final String name;
  final String? description;
  final String? imageUrl;
  final double? latitude;
  final double? longitude;
  final String? category;
  final double? rating;

  Place({
    required this.placeId,
    required this.name,
    this.description,
    this.imageUrl,
    this.latitude,
    this.longitude,
    this.category,
    this.rating,
  });

  factory Place.fromJson(Map<String, dynamic> json) {
    return Place(
      placeId: json['placeId'] ?? 0,
      name: json['name'] ?? '',
      description: json['description'],
      imageUrl: json['imageUrl'],
      latitude: json['latitude']?.toDouble(),
      longitude: json['longitude']?.toDouble(),
      category: json['category'],
      rating: json['rating']?.toDouble(),
    );
  }

  Map<String, dynamic> toJson() {
    return {
      'placeId': placeId,
      'name': name,
      'description': description,
      'imageUrl': imageUrl,
      'latitude': latitude,
      'longitude': longitude,
      'category': category,
      'rating': rating,
    };
  }
}

